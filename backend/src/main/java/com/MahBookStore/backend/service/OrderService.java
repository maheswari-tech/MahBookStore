package com.MahBookStore.backend.service;

import com.MahBookStore.backend.dto.OrderDTO;
import java.util.List;

public interface OrderService {
    OrderDTO placeOrder(Long userId, Double amount, String stripeId);
    List<OrderDTO> getUserOrders(Long userId);
}

// package com.MahBookStore.backend.service;


// import com.MahBookStore.backend.dto.OrderDTO;
// import java.util.List;

// public interface OrderService {
//     OrderDTO placeOrder(Long userId, Double amount, String stripeId);
//     List<OrderDTO> getUserOrders(Long userId);
// }
