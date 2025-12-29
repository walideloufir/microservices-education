package ma.education.ms_cours.controller;

import ma.education.ms_cours.dto.EtudiantDTO;
import ma.education.ms_cours.client.EtudiantClient;
import ma.education.ms_cours.entity.Cours;
import ma.education.ms_cours.entity.Examen;
import ma.education.ms_cours.repository.CoursRepository;
import ma.education.ms_cours.repository.ExamenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cours")
public class MsCoursController {

    private final ExamenRepository examenRepo;
    private final CoursRepository coursRepo;
    private final EtudiantClient etudiantClient;

    @Value("${mes-config-ms.commandes-last:0}")
    private int commandesLast;

    public MsCoursController(ExamenRepository examenRepo, CoursRepository coursRepo, EtudiantClient etudiantClient) {
        this.examenRepo = examenRepo;
        this.coursRepo = coursRepo;
        this.etudiantClient = etudiantClient;
    }

    // ✅ Exigence CDC
    @GetMapping("/config/commandes-last")
    public int commandesLast() {
        return commandesLast;
    }

    // -------------------- C O U R S  (CRUD) --------------------
    @GetMapping
    public List<Cours> allCours() {
        return coursRepo.findAll();
    }

    @GetMapping("/{id}")
    public Cours coursById(@PathVariable Long id) {
        return coursRepo.findById(id).orElseThrow(() -> new RuntimeException("Cours not found"));
    }

    @PostMapping
    public Cours createCours(@RequestBody Cours c) {
        c.setId(null);
        return coursRepo.save(c);
    }

    @PutMapping("/{id}")
    public Cours updateCours(@PathVariable Long id, @RequestBody Cours c) {
        Cours existing = coursById(id);
        existing.setTitre(c.getTitre());
        return coursRepo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteCours(@PathVariable Long id) {
        coursRepo.deleteById(id);
    }

    // -------------------- E X A M E N S  (CRUD) --------------------
    @GetMapping("/examens")
    public List<Examen> allExamens() {
        return examenRepo.findAll();
    }

    @GetMapping("/examens/{id}")
    public Examen examenById(@PathVariable Long id) {
        return examenRepo.findById(id).orElseThrow(() -> new RuntimeException("Examen not found"));
    }

    @GetMapping("/examens/etudiant/{etudiantId}")
    public List<Examen> examensParEtudiant(@PathVariable Long etudiantId) {
        return examenRepo.findByEtudiantId(etudiantId);
    }

    @PostMapping("/examens")
    public Examen createExamen(@RequestBody Examen e) {
        e.setId(null);
        return examenRepo.save(e);
    }

    @PutMapping("/examens/{id}")
    public Examen updateExamen(@PathVariable Long id, @RequestBody Examen e) {
        Examen existing = examenById(id);
        existing.setSujet(e.getSujet());
        existing.setDateExamen(e.getDateExamen());
        existing.setEtudiantId(e.getEtudiantId());
        return examenRepo.save(existing);
    }

    @DeleteMapping("/examens/{id}")
    public void deleteExamen(@PathVariable Long id) {
        examenRepo.deleteById(id);
    }

    // ✅ Test Feign (reste utile)
    @GetMapping("/etudiants/{id}")
    public EtudiantDTO getEtudiant(@PathVariable Long id) {
        return etudiantClient.getEtudiant(id);
    }
}