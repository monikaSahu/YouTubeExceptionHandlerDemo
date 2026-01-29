package com.exceptionHandler.exceptionHandler.controller;

import com.exceptionHandler.exceptionHandler.model.Product;
import com.exceptionHandler.exceptionHandler.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping(value = "/getProduct", produces = {"application/json"})
    public ResponseEntity<Product> getProductDataById(@RequestParam("pid") String pid){
      Product product =   productService.findProductById(Integer.valueOf(pid));
      return new ResponseEntity<>(product, HttpStatus.OK);

    }
}
