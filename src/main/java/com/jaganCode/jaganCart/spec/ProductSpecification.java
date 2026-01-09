package com.jaganCode.jaganCart.spec;

import com.jaganCode.jaganCart.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> hasCategory(String category){
        return (root, query, criteriaBuilder) -> category == null ? null :  criteriaBuilder.equal(root.get("category"),category);
    }

    public static Specification<Product> hasPriceBetween(Double minPrice , Double maxPrice){
        return (root , query , criteriaBuilder) -> {
            if(minPrice == null && maxPrice == null){
                return null;
            }else if(minPrice == null && maxPrice != null){
                return criteriaBuilder.lessThanOrEqualTo(root.get("price"),maxPrice);
            }else if(minPrice != null && maxPrice == null){
                return criteriaBuilder.greaterThanOrEqualTo(root.get("price"),minPrice);
            }else if (minPrice != null && maxPrice != null){
                return criteriaBuilder.between(root.get("price"),minPrice , maxPrice);
            }
            return null;
        };
    }

    public static Specification<Product> hasKeyword(String keyword){
        return (root , query , criteriaBuilder) -> {
            if(keyword == null || keyword.isEmpty()){
                return null;
            }else {
                return criteriaBuilder.or(criteriaBuilder.like(root.get("name"), "%" + keyword.toLowerCase() + "%"),
                        criteriaBuilder.like(root.get("description"), "%" + keyword.toLowerCase() + "%"));
            }
        };
    }

    public static Specification<Product> ratingsGreaterThan(Double ratings){
        return (root , query , criteriaBuilder) -> {
            if(ratings == null){
                return null;
            }else{
                return criteriaBuilder.greaterThanOrEqualTo(root.get("ratings"),ratings);
            }
        };
    }

}
