package com.ecommerce.product.service.impl;

import com.ecommerce.product.dto.ProductDto;
import com.ecommerce.product.entity.Category;
import com.ecommerce.product.entity.Product;
import com.ecommerce.product.mapper.ProductMapper;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final String uploadDir = System.getProperty("user.dir") + "/uploads/products/";

    @Override
    public ProductDto createProduct(ProductDto dto) {
        Category category = null;
        if (dto.getCategoryId() != null) {
            category = new Category();
            category.setId(dto.getCategoryId());
        }
        Product product = productMapper.toEntity(dto, category);
        Product savedProduct = productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Override
    public ProductDto updateProduct(Long id, ProductDto dto) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product is not found"));
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setDiscountPrice(dto.getDiscountPrice());
        if (dto.getCategoryId() != null) {
            Category category = new Category();
            category.setId(dto.getCategoryId());
            product.setCategory(category);
        }
        return productMapper.toDto(productRepository.save(product));
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);

    }

    @Override
    public ProductDto getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product is not found"));
        return productMapper.toDto(product);
    }

    @Override
    public Page<ProductDto> getAllProduct(int page, int size, String sortBy, String sortDirection) {
        Sort sort = sortDirection.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
      /*   Sort sort = null;
        if (sortDirection.equalsIgnoreCase("asc")) {
            sort = Sort.by(sortDirection).ascending();
        } else {
            sort = Sort.by(sortDirection).descending();
        }*/

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.findAll(pageable);
        // return productPage.map(product -> productMapper.toDto(product));
        return productPage.map(productMapper::toDto);
    }

    @Override
    public Page<ProductDto> searchProduct(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productsPage = productRepository.searchProducts(keyword, pageable);
        // return productsPage.map(product -> productMapper.toDto(product));
        return productsPage.map(productMapper::toDto);
    }

    @Override
    public Page<ProductDto> filterProduct(Long categoryId, Double minPrice, Double maxPrice, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productRepository.findByPriceBetween(minPrice, maxPrice, pageable);
        //return productPage.map(product ->productMapper.toDto(product));
        return productPage.map(productMapper::toDto);
    }

    @Override
    public Page<ProductDto> advanceFilter(String keyword, Long categoryId, Double minPrice, Double maxPrice, int page, int size, String sortBy, String sortDirection) {
        Sort sort = sortDirection.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Product> productPage = productRepository.advanceFilter(keyword, categoryId, minPrice, maxPrice, pageable);
        //return productPage.map(product -> productMapper.toDto(product));
        return productPage.map(productMapper::toDto);
    }


    @Override
    public ProductDto uploadImage(Long productId, MultipartFile file) throws IOException {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        if (file.isEmpty()) {
            throw new RuntimeException("Image file is empty");
        }
        long maxSize = 2 * 2024 * 2024; //2mb
        if (file.getSize() > maxSize) {
            throw new RuntimeException("File size must be less then 2MB");
        }

        List<String> allowType = List.of("image/jpeg", "image/png", "image/jpg");
        if (!allowType.contains(file.getContentType())) {
            throw new RuntimeException("Only jpeg,png and jpg are allowed");
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null || !originalName.contains(".")) {
            throw new RuntimeException("invalid file name");
        }

        String extension = originalName.substring(originalName.lastIndexOf(".") + 1).toLowerCase();
        List<String> allowExtension = List.of("jpg", "png", "jpeg");
        if (!allowExtension.contains(extension)) {
            throw new RuntimeException("invalid image extension");
        }

        //for check folder created or not
        File folder = new File(uploadDir);
        if (!folder.exists()) {
            folder.mkdirs(); //folder create ho jayega
        }
        String fileName = UUID.randomUUID().toString() + "." + extension;
        Path filePath = Paths.get(uploadDir + fileName);
        Files.write(filePath, file.getBytes());
        String imageUrl = "/product/images/" + fileName;

        product.setImageUrl(imageUrl); //set image url in product
        Product savedProduct = productRepository.save(product);

        return productMapper.toDto(savedProduct);
    }

}
