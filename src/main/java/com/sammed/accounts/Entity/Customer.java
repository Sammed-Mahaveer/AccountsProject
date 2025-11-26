package com.sammed.accounts.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="customer")
public class Customer extends BaseEntity {

    @Id
    @Column(name="customer_id")
    private Long customerId;

    @Column(name="name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name="mobile_number")
    private String mobileNumber;
}
