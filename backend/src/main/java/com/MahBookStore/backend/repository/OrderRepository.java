package com.MahBookStore.backend.repository;

import com.MahBookStore.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}

// package com.MahBookStore.backend.repository;


// import com.MahBookStore.backend.entity.Order;
// import com.MahBookStore.backend.entity.User;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.stereotype.Repository;
// import java.util.List;
// import java.util.Optional;

// @Repository
// public interface OrderRepository extends JpaRepository<Order, Long> {
//     // Fetch all orders belonging to a specific user
//     List<Order> findByUser(User user);
    
//     // Find an order by the Stripe Session/Payment ID
//     Optional<Order> findByStripePaymentId(String stripePaymentId);
// }
