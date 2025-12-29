package ma.fsr.tp1.cabinetmedical.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
public class RendezVous {
    @Id
    @GeneratedValue
    private Long id;
    private LocalDate dateRdv;
    private String statut;
    @ManyToOne
    private Patient patient;
    @ManyToOne
    private Medecin medecin;
}
