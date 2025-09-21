/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 18, 2025
 */
package com.asifkhan.pagination.serviceImplement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.asifkhan.pagination.entity.Product;
import com.asifkhan.pagination.repository.ProductRepository;
import com.asifkhan.pagination.serivce.ProductService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImplement implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Page<Product> getPaginatedProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findAll(pageable);
    }

    public Page<Product> getPaginatedAndSortedProducts(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return productRepository.findAll(pageable);
    }
}
