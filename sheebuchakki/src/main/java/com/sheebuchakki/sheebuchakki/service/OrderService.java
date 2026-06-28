package com.sheebuchakki.sheebuchakki.service;

import com.sheebuchakki.sheebuchakki.dto.CreateOrderRequest;
import com.sheebuchakki.sheebuchakki.dto.StatusUpdateRequest;
import com.sheebuchakki.sheebuchakki.entity.GrainOrder;
import com.sheebuchakki.sheebuchakki.entity.User;
import com.sheebuchakki.sheebuchakki.enums.OrderStatus;
import com.sheebuchakki.sheebuchakki.enums.Role;
import com.sheebuchakki.sheebuchakki.exception.OrderNotFoundException;
import com.sheebuchakki.sheebuchakki.repository.GrainOrderRepository;
import com.sheebuchakki.sheebuchakki.repository.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final UserRepository userRepository;
    private final GrainOrderRepository grainOrderRepository;
    private final PasswordEncoder passwordEncoder;




    public GrainOrder createOrder(CreateOrderRequest request) {

        User customer = userRepository
                .findByPhoneNumber(request.getPhoneNumber())
                .orElseGet(() -> {

                    User newUser = new User();

                    newUser.setName(request.getCustomerName());
                    newUser.setPhoneNumber(request.getPhoneNumber());
                    newUser.setRole(Role.CUSTOMER);
                    newUser.setPassword(
                            passwordEncoder.encode(request.getPassword())
                    );
                    return userRepository.save(newUser);
                });

        GrainOrder order = new GrainOrder();

        order.setCustomer(customer);
        order.setWeight(request.getWeight());
        order.setGrainType(request.getGrainType());
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());

        return grainOrderRepository.save(order);
    }


    public List<GrainOrder> getAllOrders() {
        return grainOrderRepository.findAll();
    }

    public GrainOrder updateStatus(
            Long orderId,
            StatusUpdateRequest request,
            Authentication authentication
    ) {

        User loggedInUser = userRepository
                .findByPhoneNumber(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (loggedInUser.getRole() != Role.OWNER) {
            throw new AccessDeniedException("Only owner can update order status");
        }

        GrainOrder order = grainOrderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id " + orderId));

        order.setStatus(request.getStatus());

        return grainOrderRepository.save(order);
    }


    public List<GrainOrder> getOrdersByPhoneNumber(
            String phoneNumber
    ) {

        User customer = userRepository
                .findByPhoneNumber(phoneNumber)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        return grainOrderRepository.findByCustomer(customer);
    }

    public GrainOrder getOrderById(
            Long orderId,
            Authentication authentication
    ) {

        User loggedInUser = userRepository
                .findByPhoneNumber(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        GrainOrder order = grainOrderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        if (loggedInUser.getRole() != Role.OWNER &&
                !order.getCustomer().getId().equals(loggedInUser.getId())) {

            throw new AccessDeniedException("Access denied");
        }

        return order;
    }

    public GrainOrder markOrderUrgent(
            Long orderId,
            Authentication authentication
    ) {

        User loggedInUser = userRepository
                .findByPhoneNumber(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        GrainOrder order = grainOrderRepository
                .findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        if (loggedInUser.getRole() != Role.OWNER &&
                !order.getCustomer().getId().equals(loggedInUser.getId())) {

            throw new AccessDeniedException("Access denied");
        }

        order.setUrgent(true);

        return grainOrderRepository.save(order);
    }

    public List<GrainOrder> getUrgentOrders() {

        return grainOrderRepository.findByUrgentTrue();
    }
}