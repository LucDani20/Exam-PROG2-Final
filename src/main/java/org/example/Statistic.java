package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.time.Instant;

@AllArgsConstructor
@Getter

public class Statistic extends Etudiant {
    public List<Etudiant> getLateFees(List<Etudiant> fees, Instant t){
        return Frais.stream.
                filter(Frais -> Frais.deadlinePayment().isBefore(t)).
                map(Frais::montant).get();
    }

    public double getTotalMissingFees(List<Etudiant>fees, Instant t){
        return Frais.
    }
}
