package ma.education.ms_etudiants.controller;

import ma.education.ms_etudiants.entity.Etudiant;
import ma.education.ms_etudiants.service.EtudiantService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantService service;

    @Value("${mes-config-ms.commandes-last:0}")
    private int commandesLast;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public List<Etudiant> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Etudiant byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @PostMapping
    public Etudiant create(@RequestBody Etudiant e) {
        return service.create(e);
    }

    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant e) {
        return service.update(id, e);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/config/commandes-last")
    public int commandesLast() {
        return commandesLast;
    }
}
