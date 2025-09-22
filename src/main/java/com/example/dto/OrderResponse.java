package com.example.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponse {
    private String orderName;
    private String status;
    private String message;
}
