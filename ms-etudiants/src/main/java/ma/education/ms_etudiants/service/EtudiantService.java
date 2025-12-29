package ma.education.ms_etudiants.service;

import ma.education.ms_etudiants.entity.Etudiant;
import ma.education.ms_etudiants.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final EtudiantRepository repo;

    public EtudiantService(EtudiantRepository repo) {
        this.repo = repo;
    }

    public List<Etudiant> all() {
        return repo.findAll();
    }

    public Etudiant byId(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Etudiant not found"));
    }

    public Etudiant create(Etudiant e) {
        e.setId(null);
        return repo.save(e);
    }

    public Etudiant update(Long id, Etudiant e) {
        Etudiant existing = byId(id);
        existing.setNom(e.getNom());
        existing.setEmail(e.getEmail());
        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}