package ma.education.ms_interface.dto;

public class CoursDTO {
    private Long id;
    private String titre;

    public CoursDTO() {}

    public Long getId() { return id; }
    public String getTitre() { return titre; }

    public void setId(Long id) { this.id = id; }
    public void setTitre(String titre) { this.titre = titre; }
}