package com.exceptionHandler.exceptionHandler.service;

import com.exceptionHandler.exceptionHandler.exception.NoProductFoundException;
import com.exceptionHandler.exceptionHandler.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public Product findProductById(Integer pid) {
        if (pid == 101) {
            return new Product("101", "Keyboard", 800.00);
        } else {
            throw new NoProductFoundException("No Product Found");
        }
    }
}
