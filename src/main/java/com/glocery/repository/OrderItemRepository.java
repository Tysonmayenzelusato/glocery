package com.glocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.glocery.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    boolean existsByItemId(Long itemId);

}
