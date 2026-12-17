package com.app.ecom.controller;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.dto.CartItemResponse;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.service.CartService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Transactional
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User-ID") String userID,
            @RequestBody CartItemRequest request
    ){
        if(!cartService.addToCart(userID, request)) {
            return ResponseEntity.badRequest().body("Product Out of Stcock OR User Not Found Or Product Not found");
        }
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    //to remove item from cart
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(
            @RequestHeader("X-User-ID") String userId,
            @PathVariable Long productId
    ){
        boolean deleted = cartService.deleteItemFromCart(userId, productId);
        return deleted ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();

    }

    //fetch the cart
    @GetMapping
    public ResponseEntity<List<CartItemResponse>> fetchCartItems(
            @RequestHeader("X-User-ID") String userId
    ){
        return ResponseEntity.ok(cartService.getAllCartItems(userId));
    }

}
