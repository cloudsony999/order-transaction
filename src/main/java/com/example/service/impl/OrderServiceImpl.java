package com.example.service.impl;

import com.example.dto.OrderRequest;
import com.example.dto.OrderResponse;
import com.example.entity.Order;
import com.example.entity.Payment;
import com.example.exception.PaymentException;
import com.example.repository.OrderRepository;
import com.example.repository.PaymentRepository;
import com.example.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    private PaymentRepository paymentRepository;
    private OrderRepository orderRepository;

    @Autowired
    public OrderServiceImpl(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }
     @Override
     @Transactional
    public OrderResponse placeOrder(OrderRequest orderRequest) {
        Order order=orderRequest.getOrder();
        order.setStatus("In Progress");
        order.setOrderName(UUID.randomUUID().toString());
        orderRepository.save(order);

        IO.println("Order Placed Successfully");

         Payment payment=orderRequest.getPayment();

         //to understand transaction we assume payment will fail if any card other than DEBIT CARD is used...

         if(!payment.getType().equals("DEBIT")){
             throw new PaymentException("................PAYMENT CARD TYPE DO NOT SUPPORT IN THIS APPLICATION..........");
         }
         payment.setOrderId(order.getOrderId());
         paymentRepository.save(payment);

         IO.println("Payment completed Successfully");

         OrderResponse orderResponse=new OrderResponse();
         orderResponse.setOrderName(order.getOrderName());
         orderResponse.setStatus(order.getStatus());
         orderResponse.setMessage("-------------------------------SUCCESS----------------------------");
        return orderResponse;
    }
}
