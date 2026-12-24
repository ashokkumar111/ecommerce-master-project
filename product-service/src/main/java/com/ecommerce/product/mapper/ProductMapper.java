package com.ecommerce.product.mapper;
import com.ecommerce.product.dto.ProductDto;
import com.ecommerce.product.entity.Category;
import com.ecommerce.product.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    /**Convert Entity to Dto**/
    public ProductDto toDto(Product product){
        return ProductDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .discountPrice(product.getDiscountPrice())
                .quantity(product.getQuantity())
                .brand(product.getBrand())
                .imageUrl(product.getImageUrl())
                .categoryId(
                        product.getCategory()!=null ? product.getCategory().getId() : null
                )
                .build();
    }


    /**Convert Dto to Entity**/
    public Product toEntity(ProductDto productDto, Category category){
        return Product.builder()
                .name(productDto.getName())
                .description(productDto.getDescription())
                .price(productDto.getPrice())
                .discountPrice(productDto.getDiscountPrice())
                .quantity(productDto.getQuantity())
                .brand(productDto.getBrand())
                .imageUrl(productDto.getImageUrl())
                .category(category)
                .build();

    }
}
