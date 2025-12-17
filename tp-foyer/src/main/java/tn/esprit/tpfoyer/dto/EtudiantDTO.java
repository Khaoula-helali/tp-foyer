package tn.esprit.tpfoyer.dto;

import lombok.*;

/**
 * DTO pour l'entité Etudiant
 * - Masque les informations sensibles (CIN)
 * - Simplifie la date de naissance en String
 * - Ne contient pas les relations avec Reservation
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EtudiantDTO {
    
    private Long idEtudiant;
    
    private String nomEt;
    
    private String prenomEt;
    
    private String ecole;
    
    // Date formatée au format "dd/MM/yyyy" au lieu de Date
    private String dateNaissance;
}
