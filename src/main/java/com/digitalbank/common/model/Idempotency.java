package com.digitalbank.common.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
@Table(name = "IDEMPOTENCY_RECORDS")
public class Idempotency {

    @Id
    @Column(length = 64)
    private String idempotencyKey;

    @Column(name = "response_status", length = 3)
    private int responseStatus;

    @Column(name = "response_json", length = 1000)
    private String responseJson;

    private LocalDateTime createdAt = LocalDateTime.now();
}

