package com.ecommerce.product.controller;
import com.ecommerce.product.dto.ProductDto;
import com.ecommerce.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(
            @RequestBody ProductDto productDto) {
        return ResponseEntity.ok().body(productService.createProduct(productDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(
            @PathVariable("id") Long productId,
            @RequestBody ProductDto productDto) {
        return ResponseEntity.ok().body(productService.updateProduct(productId, productDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> updateProduct(
            @PathVariable("id") Long productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.ok().body("Product deleted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProduct(
            @PathVariable("id") Long productId) {
        return ResponseEntity.ok().body(productService.getProductById(productId));
    }

    @GetMapping
    public ResponseEntity<Page<ProductDto>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {
        Page<ProductDto> products = productService.getAllProduct(page, size, sortBy, sortDirection);
        return ResponseEntity.ok().body(products);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductDto>> searchProduct(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ProductDto> pages = productService.searchProduct(keyword, page, size);
        return ResponseEntity.ok().body(pages);
    }

    @GetMapping("/filter")
    public ResponseEntity<Page<ProductDto>> filterProduct(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Page<ProductDto> pages = productService.filterProduct(categoryId, minPrice, maxPrice, page, size);
        return ResponseEntity.ok().body(pages);
    }

    @GetMapping("/advance_filter")
    public ResponseEntity<Page<ProductDto>> advanceFilter(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {

        Page<ProductDto> pages = productService.advanceFilter(keyword, categoryId, minPrice, maxPrice, page, size, sortBy, sortDirection);
        return ResponseEntity.ok().body(pages);
    }

    @PostMapping("/{id}/upload-image")
    public ResponseEntity<ProductDto>uploadImage(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {

        return ResponseEntity.ok(productService.uploadImage(id,file));
    }


}
