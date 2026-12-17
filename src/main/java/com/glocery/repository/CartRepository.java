package com.glocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.glocery.model.Cart;
import com.glocery.model.Item;
import com.glocery.model.User;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    List<Cart> findByUser(User user);
    boolean existsByItemId(Long itemId);
    Optional<Cart> findByUserAndItem(User user, Item item);
    void deleteByUserAndItem(User user, Item item);
}
