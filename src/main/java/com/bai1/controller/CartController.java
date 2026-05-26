package com.bai1.controller;

import com.bai1.dto.CartItemRequest;
import com.bai1.entity.CartItem;
import com.bai1.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addToCart(@Valid @RequestBody CartItemRequest request) {

        log.info("API POST /api/cart/add được gọi");

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable String userId) {

        log.info("API GET /api/cart/{} được gọi", userId);

        return cartService.getCartByUser(userId);
    }
}

