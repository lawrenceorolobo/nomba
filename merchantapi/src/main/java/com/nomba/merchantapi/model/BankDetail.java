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
@Entity(name = "AccountDetail")
@Table(name = "AccountDetail")
public class BankDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "accountNumber", unique = true, nullable = false)
    private String accountNumber;

    @Column(name = "bank", nullable = false)
    private String bank;

    @Column(name = "bvn", nullable = false)
    private String bvn;

    @Column(name = "accountName", nullable = false)
    private String accountName;

    @Column(name = "initiated_time", nullable = false)
    private LocalDateTime initiatedTime;

}
