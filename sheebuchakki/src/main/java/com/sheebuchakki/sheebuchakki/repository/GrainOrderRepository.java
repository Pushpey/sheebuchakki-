package com.sheebuchakki.sheebuchakki.repository;

import com.sheebuchakki.sheebuchakki.entity.GrainOrder;
import com.sheebuchakki.sheebuchakki.entity.User;
import com.sheebuchakki.sheebuchakki.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GrainOrderRepository extends JpaRepository<GrainOrder, Long> {

    List<GrainOrder> findByCustomer(User customer);

    List<GrainOrder> findByStatus(OrderStatus status);

    List<GrainOrder> findByUrgentTrue();
}