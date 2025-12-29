package ma.education.ms_interface.controller;

import ma.education.ms_interface.client.CoursClient;
import ma.education.ms_interface.client.EtudiantClient;
import ma.education.ms_interface.dto.EtudiantDTO;
import ma.education.ms_interface.dto.EtudiantDetailsDTO;
import ma.education.ms_interface.dto.ExamenDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/portail")
public class PortailController {

    private final EtudiantClient etudiantClient;
    private final CoursClient coursClient;

    public PortailController(EtudiantClient etudiantClient, CoursClient coursClient) {
        this.etudiantClient = etudiantClient;
        this.coursClient = coursClient;
    }

    // Liste simple pour le front
    @GetMapping("/etudiants")
    public List<EtudiantDTO> etudiants() {
        return etudiantClient.all();
    }

    // Agrégation: Etudiant + Examens
    @GetMapping("/etudiants/{id}/details")
    public EtudiantDetailsDTO details(@PathVariable Long id) {
        EtudiantDTO etudiant = etudiantClient.byId(id);
        List<ExamenDTO> examens = coursClient.examensParEtudiant(id);
        return new EtudiantDetailsDTO(etudiant, examens);
    }
}