package ma.education.ms_interface.dto;

import java.util.List;

public class EtudiantDetailsDTO {
    private EtudiantDTO etudiant;
    private List<ExamenDTO> examens;

    public EtudiantDetailsDTO() {}

    public EtudiantDetailsDTO(EtudiantDTO etudiant, List<ExamenDTO> examens) {
        this.etudiant = etudiant;
        this.examens = examens;
    }

    public EtudiantDTO getEtudiant() { return etudiant; }
    public List<ExamenDTO> getExamens() { return examens; }

    public void setEtudiant(EtudiantDTO etudiant) { this.etudiant = etudiant; }
    public void setExamens(List<ExamenDTO> examens) { this.examens = examens; }
}