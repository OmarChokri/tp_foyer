package tn.fst.tp_foyer.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;
import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtudiant;
    private String nomEt;
    private String prenomEt;
    private String cin;

    @Temporal(TemporalType.DATE)
    private Date dateNaissance;
    private String ecole;

    @ManyToMany(mappedBy = "etudiants")
    private List<Reservation> reservations;
}