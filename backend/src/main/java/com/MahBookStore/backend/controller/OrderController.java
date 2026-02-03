package com.MahBookStore.backend.controller;

import com.MahBookStore.backend.dto.OrderDTO;
import com.MahBookStore.backend.dto.OrderRequest;
import com.MahBookStore.backend.entity.User;
import com.MahBookStore.backend.repository.UserRepository;
import com.MahBookStore.backend.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Order Management")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserRepository userRepository;

    // ✅ JWT-SECURED ORDER PLACEMENT
    @PostMapping("/place")
public ResponseEntity<OrderDTO> placeOrder(
        @RequestBody OrderRequest request,
        @AuthenticationPrincipal UserDetails userDetails
) {
    if (userDetails == null) {
        return ResponseEntity.status(401).build();
    }

    String email = userDetails.getUsername();

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    OrderDTO order = orderService.placeOrder(
            user.getId(),
            request.getAmount(),
            request.getStripeId()
    );

    return ResponseEntity.ok(order);
}
@GetMapping("/user")
public ResponseEntity<List<OrderDTO>> getUserOrders(@AuthenticationPrincipal UserDetails userDetails) {
    String email = userDetails.getUsername();
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
    
    List<OrderDTO> orders = orderService.getUserOrders(user.getId());
    return ResponseEntity.ok(orders);
}

}

// package com.MahBookStore.backend.controller;

// import com.MahBookStore.backend.dto.OrderDTO;
// import com.MahBookStore.backend.dto.UserDTO;
// import com.MahBookStore.backend.service.OrderService;
// import com.MahBookStore.backend.service.UserService;
// import io.swagger.v3.oas.annotations.Operation;
// import io.swagger.v3.oas.annotations.tags.Tag;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.security.Principal;
// import java.util.List;

// @RestController
// @RequestMapping("/api/orders")
// @Tag(name = "Order Management", description = "Endpoints for processing and viewing orders")
// public class OrderController {

//     @Autowired
//     private OrderService orderService;

//     @Autowired
//     private UserService userService;

//     // ✅ Place an order for the logged-in user
//     @PostMapping("/place")
//     @Operation(summary = "Place an order", description = "Saves order details after a successful Stripe payment")
//     public ResponseEntity<OrderDTO> placeOrder(
//             @RequestParam Double amount,
//             @RequestParam String stripeId,
//             Principal principal  // Spring injects authenticated user from JWT
//     ) {
//         // 1️⃣ Get user email from JWT token
//         String email = principal.getName();

//         // 2️⃣ Fetch user details from service
//         UserDTO userDTO = userService.getUserByEmail(email);

//         if (userDTO == null || userDTO.getId() == null) {
//             return ResponseEntity.status(403).build(); // User not found
//         }

//         // 3️⃣ Place order
//         OrderDTO order = orderService.placeOrder(userDTO.getId(), amount, stripeId);

//         return ResponseEntity.ok(order);
//     }

//     // ✅ Get order history for logged-in user
//     @GetMapping("/user")
//     @Operation(summary = "Get user orders", description = "Fetch the order history for the logged-in user")
//     public ResponseEntity<List<OrderDTO>> getUserOrders(Principal principal) {
//         String email = principal.getName();
//         UserDTO userDTO = userService.getUserByEmail(email);

//         if (userDTO == null || userDTO.getId() == null) {
//             return ResponseEntity.status(403).build(); // User not found
//         }

//         List<OrderDTO> orders = orderService.getUserOrders(userDTO.getId());
//         return ResponseEntity.ok(orders);
//     }
// }
