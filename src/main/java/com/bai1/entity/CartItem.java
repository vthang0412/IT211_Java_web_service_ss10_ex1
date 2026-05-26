package com.bai1.entity;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {
    private Long id;
    private String userId;
    private String productId;
    private Integer quantity;
}
