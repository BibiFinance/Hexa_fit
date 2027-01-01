package fr.epsi.hexa_fit.hexa_fit_ap.entity;
import jakarta.persistence.*;


//les @ sont des annotations pour Hibernate (db)
// Les annotations portent une majuscule
@Entity
public class Room {
    //declarer un attributs = porté type nom
    @Id

    //communique a Hibernate  (db) le fait de mettre automatiquement l'id
    @GeneratedValue(strategy= GenerationType.IDENTITY)

    //attributs :
    private Long id;
    @Column(nullable = false, unique = true)
    private String name;
    @Column(nullable=false)
    private int capacity;
    //Obliger pour JPA
    protected Room(){}
    //Constructeur
    public Room(String name, int capacity){
        this.name = name;
        this.capacity = capacity;
    }
    //Getter = porte type getnom
    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getCapacity(){
        return capacity;
    }

    //Setter (pas pour Id car il n'est pas modifiable)

    public void setName(String name){this.name = name;}

    public void setCapacity(int capacity){this.capacity = capacity;}
}