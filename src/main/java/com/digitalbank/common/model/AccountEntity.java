package com.digitalbank.common.model;

import com.digitalbank.common.enums.AccountStatus;
import com.digitalbank.common.enums.AccountSubType;
import com.digitalbank.common.enums.AccountType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ACCOUNT_DETAILS")
public class AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 7, nullable = false)
    private String cif;

    @Column(length = 36, nullable = false, unique = true, updatable = false)
    private String accountId;

    @Column(length = 10, nullable = false, unique = true)
    private String accountNumber;


    @Column(nullable = false)
    private AccountType accountType;


    @Column(nullable = false)
    private AccountSubType accountSubType;


    @Column(nullable = false)
    private AccountStatus status;

    @Column(length = 3, nullable = false)
    private String currency;

    @Column(length = 64)
    private String nickname;

    @Column(length = 64)
    private String displayName;

    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal balance;

    @Column(unique = true)
    private String accountIdentification;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime closedAt;
    private String remarks;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (balance == null) balance = BigDecimal.ZERO;
    }

    //before updating existing entity
    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}



