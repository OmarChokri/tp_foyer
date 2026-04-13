package tn.fst.tp_foyer.entity;

import java.util.List;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idChambre;

    private Long numeroChambre;

    @Enumerated(EnumType.STRING)
    private TypeChambre typeC;

    @ManyToOne
    @JoinColumn(name = "bloc_id")
    private Bloc bloc;

    @OneToMany(mappedBy = "chambre", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Reservation> reservations;

    public Chambre() {}

    public Chambre(Long idChambre, Long numeroChambre, TypeChambre typeC, Bloc bloc, List<Reservation> reservations) {
        this.idChambre = idChambre;
        this.numeroChambre = numeroChambre;
        this.typeC = typeC;
        this.bloc = bloc;
        this.reservations = reservations;
    }

    public Long getIdChambre() { return idChambre; }
    public void setIdChambre(Long idChambre) { this.idChambre = idChambre; }

    public Long getNumeroChambre() { return numeroChambre; }
    public void setNumeroChambre(Long numeroChambre) { this.numeroChambre = numeroChambre; }

    public TypeChambre getTypeC() { return typeC; }
    public void setTypeC(TypeChambre typeC) { this.typeC = typeC; }

    public Bloc getBloc() { return bloc; }
    public void setBloc(Bloc bloc) { this.bloc = bloc; }

    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
}