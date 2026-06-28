package com.sheebuchakki.sheebuchakki.controller;

import com.sheebuchakki.sheebuchakki.dto.CreateOrderRequest;
//import com.sheebuchakki.sheebuchakki.dto.StatusUpdateRequest;
import com.sheebuchakki.sheebuchakki.dto.StatusUpdateRequest;
import com.sheebuchakki.sheebuchakki.entity.GrainOrder;
import com.sheebuchakki.sheebuchakki.service.OrderService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@SecurityRequirement(name = "Bearer Authentication")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public GrainOrder createOrder(
            @Valid @RequestBody CreateOrderRequest request
    ){
        return orderService.createOrder(request);
    }

    @GetMapping
    public List<GrainOrder> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    public GrainOrder updateStatus(
            @PathVariable Long id,
            @RequestBody StatusUpdateRequest request,
            Authentication authentication
    ) {

        return orderService.updateStatus(id, request ,authentication);
    }


    @GetMapping("/me")
    public List<GrainOrder> getMyOrders(
            Authentication authentication
    ) {

        return orderService
                .getOrdersByPhoneNumber(authentication.getName());
    }

    @GetMapping("/{id}")
    public GrainOrder getOrderById(
            @PathVariable Long id,
            Authentication authentication
    ) {
        return orderService.getOrderById(id , authentication);
    }

    @PutMapping("/{id}/urgent")
    public GrainOrder markOrderUrgent(
            @PathVariable Long id,
            Authentication authentication
    ) {
        return orderService.markOrderUrgent(id , authentication);
    }

    @GetMapping("/urgent")
    public List<GrainOrder> getUrgentOrders() {

        return orderService.getUrgentOrders();
    }


}
