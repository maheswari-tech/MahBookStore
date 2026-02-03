package com.MahBookStore.backend.service.impl;

import com.MahBookStore.backend.dto.OrderDTO;
import com.MahBookStore.backend.entity.Order;
import com.MahBookStore.backend.entity.User;
import com.MahBookStore.backend.repository.OrderRepository;
import com.MahBookStore.backend.repository.UserRepository;
import com.MahBookStore.backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public OrderDTO placeOrder(Long userId, Double amount, String stripeId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setAmount(amount);
        order.setStripeId(stripeId);
        order.setOrderDate(LocalDateTime.now());
        order.setUser(user);

        Order saved = orderRepository.save(order);

        OrderDTO dto = new OrderDTO();
        dto.setId(saved.getId());
        dto.setAmount(saved.getAmount());
        dto.setStripeId(saved.getStripeId());
        dto.setOrderDate(saved.getOrderDate());

        return dto;
    }

    @Override
    public List<OrderDTO> getUserOrders(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(o -> {
                    OrderDTO dto = new OrderDTO();
                    dto.setId(o.getId());
                    dto.setAmount(o.getAmount());
                    dto.setStripeId(o.getStripeId());
                    dto.setOrderDate(o.getOrderDate());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}


//---------------------------------------------------

// package com.MahBookStore.backend.service.impl;

// import com.MahBookStore.backend.dto.OrderDTO;
// import com.MahBookStore.backend.entity.Order;
// import com.MahBookStore.backend.entity.User;
// import com.MahBookStore.backend.repository.OrderRepository;
// import com.MahBookStore.backend.repository.UserRepository;
// import com.MahBookStore.backend.service.OrderService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.time.LocalDateTime;
// import java.util.List;
// import java.util.stream.Collectors;

// @Service
// public class OrderServiceImpl implements OrderService {

//     @Autowired
//     private OrderRepository orderRepository;

//     @Autowired
//     private UserRepository userRepository;

//     @Override
//     public OrderDTO placeOrder(Long userId, Double amount, String stripeId) {

//         User user = userRepository.findById(userId)
//                 .orElseThrow(() -> new RuntimeException("User not found"));

//         Order order = new Order();
//         order.setUser(user);
//         order.setAmount(amount);
//         order.setStripeId(stripeId);
//         order.setOrderDate(LocalDateTime.now());

//         Order saved = orderRepository.save(order);

//         return new OrderDTO(
//                 saved.getId(),
//                 saved.getAmount(),
//                 saved.getStripeId(),
//                 saved.getOrderDate()
//         );
//     }

//     @Override
//     public List<OrderDTO> getUserOrders(Long userId) {
//         return orderRepository.findByUserId(userId)
//                 .stream()
//                 .map(o -> new OrderDTO(
//                         o.getId(),
//                         o.getAmount(),
//                         o.getStripeId(),
//                         o.getOrderDate()
//                 ))
//                 .collect(Collectors.toList());
//     }
// }

//----------------------------------------------------

// package com.MahBookStore.backend.service.impl;

// import com.MahBookStore.backend.dto.OrderDTO;
// import com.MahBookStore.backend.entity.Order;   
// import com.MahBookStore.backend.entity.User;
// import com.MahBookStore.backend.repository.OrderRepository;
// import com.MahBookStore.backend.repository.UserRepository;
// import com.MahBookStore.backend.service.OrderService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import java.time.LocalDateTime;
// import java.util.List;
// import java.util.stream.Collectors;

// @Service
// public class OrderServiceImpl implements OrderService {
//     @Autowired
//     private OrderRepository orderRepository;
//     @Autowired
//     private UserRepository userRepository;

//     @Override
//     public OrderDTO placeOrder(Long userId, Double amount, String stripeId) {
//         User user = userRepository.findById(userId).orElseThrow();
//         Order order = new Order();
//         order.setUser(user);
//         order.setTotalAmount(amount);
//         order.setStripePaymentId(stripeId);
//         order.setStatus("SUCCESS");
//         order.setOrderDate(LocalDateTime.now());
        
//         orderRepository.save(order);
        
//         OrderDTO dto = new OrderDTO();
//         dto.setOrderId(order.getId());
//         dto.setTotalAmount(amount);
//         dto.setStatus("SUCCESS");
//         return dto;
//     }

//     @Override
//     public List<OrderDTO> getUserOrders(Long userId) {
//         User user = userRepository.findById(userId).orElseThrow();
//         return orderRepository.findByUser(user).stream().map(o -> {
//             OrderDTO d = new OrderDTO();
//             d.setOrderId(o.getId());
//             d.setTotalAmount(o.getTotalAmount());
//             return d;
//         }).collect(Collectors.toList());
//     }
// }