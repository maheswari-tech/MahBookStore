package com.MahBookStore.backend.controller;

import com.MahBookStore.backend.dto.PaymentRequestDTO;
import com.MahBookStore.backend.service.StripeService;
import com.stripe.model.PaymentIntent;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final StripeService stripeService;

    public PaymentController(StripeService stripeService) {
        this.stripeService = stripeService;
    }

    @PostMapping("/create-intent")
    public Map<String, String> createPaymentIntent(
            @RequestBody PaymentRequestDTO request
    ) throws Exception {

        PaymentIntent intent =
                stripeService.createPaymentIntent(request.getAmount());

        Map<String, String> response = new HashMap<>();
        response.put("clientSecret", intent.getClientSecret());

        return response;
    }
}
