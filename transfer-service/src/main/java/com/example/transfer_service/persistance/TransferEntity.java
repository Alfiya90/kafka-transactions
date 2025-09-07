package com.example.transfer_service.persistance;


import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.math.BigDecimal;


@Entity
@Table(name="transfers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransferEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name ="senderId")
    private String senderId;
    @Column(name ="recepientId")
    private String recepientId;
    @Column(name ="amount")
    private BigDecimal amount;
}
