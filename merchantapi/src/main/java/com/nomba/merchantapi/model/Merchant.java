package com.nomba.merchantapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity(name = "Merchant")
@Table(name = "MERCHANT")
public class Merchant {
    @Column(name = "merchantName", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "apiKey", nullable = false)
    private String apiKey;

    @Column(name = "apiSecret", nullable = false)
    private String apiSecret;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "createdAt")
    private Date createdAt;

}
