package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "tranorder")
public class Order {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long orderId;
private String orderName;
private int quantity;
private String status;




}
