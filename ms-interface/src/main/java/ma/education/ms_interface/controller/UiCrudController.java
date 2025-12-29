package ma.education.ms_interface.controller;

import ma.education.ms_interface.client.CoursClient;
import ma.education.ms_interface.client.EtudiantClient;
import ma.education.ms_interface.dto.CoursDTO;
import ma.education.ms_interface.dto.EtudiantDTO;
import ma.education.ms_interface.dto.ExamenDTO;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ui")
public class UiCrudController {

    private final EtudiantClient etudiantClient;
    private final CoursClient coursClient;

    public UiCrudController(EtudiantClient etudiantClient, CoursClient coursClient) {
        this.etudiantClient = etudiantClient;
        this.coursClient = coursClient;
    }

    // ===================== CREATE =====================

    // ✅ Créer étudiant
    @PostMapping("/etudiants")
    public String createEtudiant(@ModelAttribute("newEtudiant") EtudiantDTO dto,
                                 RedirectAttributes ra) {
        if (dto.getNom() == null || dto.getNom().isBlank()) {
            ra.addFlashAttribute("msg", "Nom obligatoire");
            return "redirect:/ui";
        }
        etudiantClient.create(dto);
        ra.addFlashAttribute("msg", "Étudiant créé ✅");
        return "redirect:/ui";
    }

    // ✅ Créer examen
    @PostMapping("/examens")
    public String createExamen(@ModelAttribute("newExamen") ExamenDTO dto,
                               RedirectAttributes ra) {
        if (dto.getEtudiantId() == null) {
            ra.addFlashAttribute("msg", "Choisis un étudiant (etudiantId manquant)");
            return "redirect:/ui";
        }
        if (dto.getSujet() == null || dto.getSujet().isBlank()) {
            ra.addFlashAttribute("msg", "Sujet obligatoire");
            return "redirect:/ui/etudiants/" + dto.getEtudiantId();
        }
        coursClient.createExamen(dto);
        ra.addFlashAttribute("msg", "Examen créé ✅");
        return "redirect:/ui/etudiants/" + dto.getEtudiantId();
    }

    // ✅ Créer cours (MANQUAIT chez toi)
    @PostMapping("/cours")
    public String createCours(@ModelAttribute("newCours") CoursDTO dto,
                              RedirectAttributes ra) {
        if (dto.getTitre() == null || dto.getTitre().isBlank()) {
            ra.addFlashAttribute("msg", "Titre obligatoire");
            return "redirect:/ui";
        }
        coursClient.createCours(dto);
        ra.addFlashAttribute("msg", "Cours créé ✅");
        return "redirect:/ui";
    }

    // ===================== DELETE =====================

    @PostMapping("/etudiants/{id}/delete")
    public String deleteEtudiant(@PathVariable Long id, RedirectAttributes ra) {
        etudiantClient.delete(id);
        ra.addFlashAttribute("msg", "Étudiant supprimé ✅");
        return "redirect:/ui";
    }

    @PostMapping("/cours/{id}/delete")
    public String deleteCours(@PathVariable Long id, RedirectAttributes ra) {
        coursClient.deleteCours(id);
        ra.addFlashAttribute("msg", "Cours supprimé ✅");
        return "redirect:/ui";
    }

    @PostMapping("/examens/{id}/delete")
    public String deleteExamen(@PathVariable Long id,
                               @RequestParam("etudiantId") Long etudiantId,
                               RedirectAttributes ra) {
        coursClient.deleteExamen(id);
        ra.addFlashAttribute("msg", "Examen supprimé ✅");
        return "redirect:/ui/etudiants/" + etudiantId;
    }

    // ===================== EDIT PAGES (GET) =====================

    @GetMapping("/etudiants/{id}/edit")
    public String editEtudiant(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantClient.byId(id));
        return "edit-etudiant";
    }

    @GetMapping("/cours/{id}/edit")
    public String editCours(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursClient.coursById(id));
        return "edit-cours";
    }

    @GetMapping("/examens/{id}/edit")
    public String editExamen(@PathVariable Long id,
                             @RequestParam("etudiantId") Long etudiantId,
                             Model model) {
        ExamenDTO ex = coursClient.examenById(id);
        model.addAttribute("examen", ex);
        model.addAttribute("etudiantId", etudiantId);
        return "edit-examen";
    }

    // ===================== EDIT SUBMIT (POST) =====================

    @PostMapping("/etudiants/{id}/edit")
    public String updateEtudiant(@PathVariable Long id,
                                 @ModelAttribute EtudiantDTO etudiant,
                                 RedirectAttributes ra) {
        etudiantClient.update(id, etudiant);
        ra.addFlashAttribute("msg", "Étudiant modifié ✅");
        return "redirect:/ui/etudiants/" + id;
    }

    @PostMapping("/cours/{id}/edit")
    public String updateCours(@PathVariable Long id,
                              @ModelAttribute CoursDTO cours,
                              RedirectAttributes ra) {
        coursClient.updateCours(id, cours);
        ra.addFlashAttribute("msg", "Cours modifié ✅");
        return "redirect:/ui";
    }

    @PostMapping("/examens/{id}/edit")
    public String updateExamen(@PathVariable Long id,
                               @RequestParam("etudiantId") Long etudiantId,
                               @ModelAttribute ExamenDTO examen,
                               RedirectAttributes ra) {
        // safe: impose l’étudiant affiché
        examen.setEtudiantId(etudiantId);

        coursClient.updateExamen(id, examen);
        ra.addFlashAttribute("msg", "Examen modifié ✅");
        return "redirect:/ui/etudiants/" + etudiantId;
    }
}