package com.ecommerce.product.repository;

import com.ecommerce.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    //List<Product> findByCategoryId(Long categoryId); /**not good:-If data size to much so it might be slow**/

    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
    Page<Product> findByPriceBetween(Double min, Double max, Pageable pageable); /** Price range return page wise**/

    Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable); //


    /**SELECT p FROM Product p WHERE p.name LIKE '%keyword%' OR p.description LIKE '%keyword%'
     *
     * The % wildcard means:
     * %phone → ends with "phone"
     * phone% → starts with "phone"
     * %phone% → contains "phone" anywhere
     *
     * if user put keyword='laptop'
     * So CONCAT('%', :keyword, '%')  it convert in String
     *   %laptop%
     *
     *
     * full query become WHERE name LIKE '%phone%'
     * **/


    @Query("SELECT p FROM Product p "+
     "WHERE LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%')) "+
    "OR LOWER(p.description) LIKE LOWER(CONCAT('%',:keyword,'%'))")
    Page<Product> searchProducts(@Param("keyword") String keyword,Pageable pageable);

    @Query("SELECT p FROM Product p "+
    "WHERE (:keyword Is NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%',:keyword,'%'))) "+
      "AND (:categoryId IS NULL OR p.category.id= :categoryId) "+
            "AND (p.price BETWEEN :minPrice AND :maxPrice)")
    Page<Product> advanceFilter(
            @Param("keyword") String keyword,
            @Param("categoryId") Long categoryId,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice,
            Pageable pageable);


    /**JPQL (Java Persistence Query Language)
     *
     *The key difference is:-
     * SQL works with database tables and columns.
     * JPQL works with Java entity classes and their fields.
     * @Query("SELECT * FROM Products WHERE price > 1000")--------SQL
     * @Query("SELECT p FROM Product p WHERE p.price > 1000")------JPQL
     *
     *
     *JPQL Keywords:-
     * SELECT:-	    Retrieve data
     * FROM:-	    Specify the entity
     * WHERE:-	    Filter results
     * ORDER BY:-	Sort results
     * GROUP BY:-	Group results
     * HAVING:-	    Filter grouped results
     * JOIN:-  	    Join related entities
     * LIKE:-       Pattern matching
     * BETWEEN:-  	Range filtering
     * IN:-  	    Match multiple values
     * IS NULL:-  	Check for null values
     * **/






}
