package com.example.LLD.Entity;

import jakarta.persistence.*;

@Entity
public class Payment
{

    @Id
    int referenceNumber;
    double amount;
    @Enumerated(EnumType.STRING)
    PaymentMode paymentMode;
    @Enumerated(EnumType.STRING)
    PaymentStatus paymentStatus;

    @ManyToOne
    Ticket ticket;


}
