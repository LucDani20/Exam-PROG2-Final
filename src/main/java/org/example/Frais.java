package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter

public class Frais {
    private final int id;
    private final String label;
    private final double montantAPayer;
    private final localdate deadlinePayment;

    public void statusFrais(){
        if(!datePayment & datePayment != montant){
            return "IN_PROGRESS";
        }else {
            return "PAID";
        }if(datePayment > dedlinePayment){
            return "LATE"
        }if(montantAPayer > montant){
            return "OVERPAID";
        }
    }
}
