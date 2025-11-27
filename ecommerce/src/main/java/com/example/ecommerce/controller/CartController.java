package com.example.ecommerce.controller;

import com.example.ecommerce.dto.AddToCartRequest;
import com.example.ecommerce.dto.UpdateCartItemRequest;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{customerId}")
    public Cart getCart(@PathVariable Long customerId) {
        return cartService.getCart(customerId);
    }

    @PostMapping("/items")
    public ResponseEntity<Cart> addItem(@RequestBody AddToCartRequest request) {
        Cart cart = cartService.addItem(request.getCustomerId(), request.getProductId(), request.getQuantity());
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PutMapping("/items/{itemId}")
    public Cart updateItemQuantity(@PathVariable Long itemId, @RequestBody UpdateCartItemRequest request) {
        return cartService.updateItemQuantity(request.getCustomerId(), itemId, request.getQuantity());
    }

    @DeleteMapping("/{customerId}/items/{itemId}")
    public ResponseEntity<Cart> removeItem(@PathVariable Long customerId, @PathVariable Long itemId) {
        Cart cart = cartService.removeItem(customerId, itemId);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long customerId) {
        cartService.clearCart(customerId);
        return ResponseEntity.noContent().build();
    }
}

