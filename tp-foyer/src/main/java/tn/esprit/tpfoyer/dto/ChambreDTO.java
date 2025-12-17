package tn.esprit.tpfoyer.dto;

import lombok.*;

/**
 * DTO pour l'entité Chambre
 * - Expose uniquement les informations de base
 * - Ne contient pas les relations avec Bloc et Reservation
 * - Renomme typeC en typeChambre pour plus de clarté
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChambreDTO {
    
    private Long idChambre;
    
    private Long numeroChambre;
    
    // Renommé pour plus de clarté dans l'API
    private String typeChambre;
    
    // Nom du bloc au lieu de l'objet complet
    private String nomBloc;
}
