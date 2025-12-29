package ma.education.ms_cours.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Examen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sujet;
    private LocalDate dateExamen;

    // On garde juste l’id étudiant (on ne partage pas les entités entre MS)
    private Long etudiantId;

    public Examen() {}

    public Examen(String sujet, LocalDate dateExamen, Long etudiantId) {
        this.sujet = sujet;
        this.dateExamen = dateExamen;
        this.etudiantId = etudiantId;
    }

    public Long getId() { return id; }
    public String getSujet() { return sujet; }
    public LocalDate getDateExamen() { return dateExamen; }
    public Long getEtudiantId() { return etudiantId; }

    public void setId(Long id) { this.id = id; }
    public void setSujet(String sujet) { this.sujet = sujet; }
    public void setDateExamen(LocalDate dateExamen) { this.dateExamen = dateExamen; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }
}