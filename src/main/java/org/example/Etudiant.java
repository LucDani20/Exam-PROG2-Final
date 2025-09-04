package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter

public class abstrait Etudiant {
    private final String id;
    private final String nom;
    private final String prenom;
    private final Instant dateEntrerHei;
    private Groupe hitorie;
    private String changementDeGroupe;

}
