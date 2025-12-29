package ma.education.ms_interface.dto;

public class ExamenDTO {
    private Long id;
    private String sujet;
    private String dateExamen;
    private Long etudiantId;

    public ExamenDTO() {}

    public Long getId() { return id; }
    public String getSujet() { return sujet; }
    public String getDateExamen() { return dateExamen; }
    public Long getEtudiantId() { return etudiantId; }

    public void setId(Long id) { this.id = id; }
    public void setSujet(String sujet) { this.sujet = sujet; }
    public void setDateExamen(String dateExamen) { this.dateExamen = dateExamen; }
    public void setEtudiantId(Long etudiantId) { this.etudiantId = etudiantId; }
}