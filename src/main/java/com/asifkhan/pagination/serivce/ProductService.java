/**
 *
 * Author: Asif Khan Email:<asif.cse12@gmail.com>
   Created Date:Sep 15, 2025
 */
package com.asifkhan.pagination.serivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.asifkhan.pagination.entity.Product;

public interface ProductService {
    
    public Page<Product> getPaginatedProducts(int page, int size) ;

    public Page<Product> getPaginatedAndSortedProducts(int page, int size, String sortBy);
}
