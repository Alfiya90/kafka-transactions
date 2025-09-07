package com.example.core;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepositRequestEvent {
    private String uuid;
    private String senderId;
    private String recepientId;
    private BigDecimal amount;
}
