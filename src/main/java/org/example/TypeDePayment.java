package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter


public class TypeDePayment {
    private int id;
    private double montantPayer;
    private Instant datePayment;
}
