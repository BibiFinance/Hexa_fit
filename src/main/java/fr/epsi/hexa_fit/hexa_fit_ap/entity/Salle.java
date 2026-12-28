package fr.epsi.hexa_fit.hexa_fit_ap.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


//les @ sont des annotations pour le posgresql
@Entity
public class Salle {
    // Les attributs portent une majuscule
    //declarer un attributs = porté type nom
    @Id
    //communique a postgresql le fait de mettre automatiquement l'id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private int capaciteMax;
}