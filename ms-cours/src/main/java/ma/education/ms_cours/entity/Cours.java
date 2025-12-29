package ma.education.ms_cours.entity;

import jakarta.persistence.*;

@Entity
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    public Cours() {}
    public Cours(String titre) { this.titre = titre; }

    public Long getId() { return id; }
    public String getTitre() { return titre; }

    public void setId(Long id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
}