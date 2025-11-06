package com.nomba.merchantapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "account_detail")
@Table(name = "account_detail")
public class BankDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", unique = true, nullable = false)
    private String accountNumber;

    @Column(name = "bank", nullable = false)
    private String bank;

    @Column(name = "bvn", nullable = false)
    private String bvn;

    @Column(name = "account_name", nullable = false)
    private String accountName;

    @Column(name = "initiated_time", nullable = false)
    private LocalDateTime initiatedTime;

}
