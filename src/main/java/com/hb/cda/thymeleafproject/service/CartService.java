package com.hb.cda.thymeleafproject.service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import com.hb.cda.thymeleafproject.entity.Product;
import com.hb.cda.thymeleafproject.repository.ProductRepository;

@Service
@SessionScope
public class CartService {

    private final ProductRepository productRepo;

    private Map<String, Product> cart = new HashMap<>();

    public CartService(ProductRepository productRepo) {
        this.productRepo = productRepo;
    }

    public void addToCart(String productId) {
        if (!cart.containsKey(productId)) {
            productRepo.findById(productId).ifPresent(prod -> cart.put(productId, prod));
        }
    }

    public void removeFromCart(String productId) {
        cart.remove(productId);
    }


    public double getTotalPrice() {
        return cart.values().stream()
                .mapToDouble(p -> p.getPrice())
                .sum();
    }

    public Collection<Product> getCartProducts() {
        return cart.values();
    }

    public void checkout() {
        for (Product product : cart.values()) {
            if (product.getStock() > 0) {
                product.setStock(product.getStock() - 1);
                productRepo.save(product);
            }
        }
        cart.clear();
    }
}
