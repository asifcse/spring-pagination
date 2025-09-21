/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 15, 2025
 */
package com.asifkhan.pagination.contorller;

import com.asifkhan.pagination.entity.Product;
import com.asifkhan.pagination.serivce.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productServiceImplement;

    @GetMapping
    public Page<Product> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return productServiceImplement.getPaginatedProducts(page, size);
    }

    @GetMapping("/sorted")
    public Page<Product> getSortedProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        return productServiceImplement.getPaginatedAndSortedProducts(page, size, sortBy);
    }
}