package com.example.core;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WithdrawalRequestEvent implements Serializable {
    private String uuid;
    private String senderId;
    private String recepientId;
    private BigDecimal amount;
}
