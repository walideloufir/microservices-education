package ma.education.ms_interface.controller;

import ma.education.ms_interface.client.CoursClient;
import ma.education.ms_interface.client.EtudiantClient;
import ma.education.ms_interface.dto.CoursDTO;
import ma.education.ms_interface.dto.EtudiantDTO;
import ma.education.ms_interface.dto.EtudiantDetailsDTO;
import ma.education.ms_interface.dto.ExamenDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/ui")
public class UiController {

    private final EtudiantClient etudiantClient;
    private final CoursClient coursClient;

    public UiController(EtudiantClient etudiantClient, CoursClient coursClient) {
        this.etudiantClient = etudiantClient;
        this.coursClient = coursClient;
    }

    // ✅ Centralise les attributs "communs" nécessaires à index.html (évite les oublis)
    private void injectCommonAttributes(Model model) {
        model.addAttribute("cours", coursClient.allCours());
        model.addAttribute("newCours", new CoursDTO());
    }

    @GetMapping
    public String home(Model model) {
        List<EtudiantDTO> etudiants = etudiantClient.all();
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("details", null);

        // objets pour les formulaires (étudiants + examens)
        model.addAttribute("newEtudiant", new EtudiantDTO());
        model.addAttribute("newExamen", new ExamenDTO());

        // ✅ cours + newCours pour le bloc cours dans index.html
        injectCommonAttributes(model);

        return "index";
    }

    @GetMapping("/etudiants/{id}")
    public String details(@PathVariable Long id, Model model) {
        List<EtudiantDTO> etudiants = etudiantClient.all();
        EtudiantDTO etudiant = etudiantClient.byId(id);
        List<ExamenDTO> examens = coursClient.examensParEtudiant(id);

        model.addAttribute("etudiants", etudiants);
        model.addAttribute("details", new EtudiantDetailsDTO(etudiant, examens));

        // objet formulaire étudiant (colonne gauche)
        model.addAttribute("newEtudiant", new EtudiantDTO());

        // objet formulaire examen (pré-rempli avec etudiantId)
        ExamenDTO newExamen = new ExamenDTO();
        newExamen.setEtudiantId(id);
        model.addAttribute("newExamen", newExamen);

        // ✅ cours + newCours (SINON Thymeleaf crash)
        injectCommonAttributes(model);

        return "index";
    }
}