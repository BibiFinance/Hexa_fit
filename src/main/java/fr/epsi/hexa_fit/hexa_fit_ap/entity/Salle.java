package fr.epsi.hexa_fit.hexa_fit_ap.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


//les @ sont des annotations pour le posgresq
// Les annotations portent une majuscule
@Entity
public class Salle {
    //declarer un attributs = porté type nom
    @Id

    //communique a postgresql le fait de mettre automatiquement l'id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    //attributs :
    private Long id;
    private String nom;
    private int capaciteMax;
    //Obliger pour JPA
    protected Salle(){}
    //Constructeur
    public Salle(String nom,int capaciteMax){
        this.nom = nom;
        this.capaciteMax = capaciteMax;
    }
    //Getter = porte type getnom
    public Long getId(){
        return id;
    }

    public String getNom(){
        return nom;
    }

    public int getCapaciteMax(){
        return capaciteMax;
    }
}