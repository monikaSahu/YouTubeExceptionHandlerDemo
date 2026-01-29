package com.exceptionHandler.exceptionHandler.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Product {
    private String pid;
    private String  pname;
    private Double price;
}
