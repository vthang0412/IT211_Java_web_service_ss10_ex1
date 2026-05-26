package com.bai1.service;

import com.bai1.dto.CartItemRequest;
import com.bai1.entity.CartItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class CartService {

    private final List<CartItem> cartItems = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public CartItem addToCart(CartItemRequest request) {

        log.info("Nhận request thêm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity());

        // Kiểm tra sản phẩm đã tồn tại chưa
        for (CartItem item : cartItems) {

            if (item.getUserId().equals(request.getUserId())
                    && item.getProductId().equals(request.getProductId())) {

                item.setQuantity(item.getQuantity() + request.getQuantity());

                log.info("Cập nhật số lượng sản phẩm thành công: productId={}, quantity={}",
                        item.getProductId(),
                        item.getQuantity());

                return item;
            }
        }

        // Nếu chưa tồn tại -> tạo mới
        CartItem newItem = CartItem.builder()
                .id(idGenerator.getAndIncrement())
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();

        cartItems.add(newItem);

        log.info("Thêm sản phẩm mới vào giỏ hàng thành công: {}", newItem);

        return newItem;
    }

    public List<CartItem> getCartByUser(String userId) {

        log.info("Lấy giỏ hàng của userId={}", userId);

        return cartItems.stream()
                .filter(item -> item.getUserId().equals(userId))
                .toList();
    }

    // CRUD bổ sung

    public List<CartItem> getAll() {
        return cartItems;
    }

    public void deleteById(Long id) {

        log.warn("Xóa sản phẩm khỏi giỏ hàng: id={}", id);

        cartItems.removeIf(item -> item.getId().equals(id));
    }
}
