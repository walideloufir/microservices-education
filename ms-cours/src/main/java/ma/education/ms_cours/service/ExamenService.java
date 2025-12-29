package ma.education.ms_cours.service;

import ma.education.ms_cours.client.EtudiantClient;
import ma.education.ms_cours.dto.EtudiantDTO;
import ma.education.ms_cours.entity.Examen;
import ma.education.ms_cours.repository.ExamenRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamenService {

    private final ExamenRepository repo;
    private final EtudiantClient etudiantClient;

    public ExamenService(ExamenRepository repo, EtudiantClient etudiantClient) {
        this.repo = repo;
        this.etudiantClient = etudiantClient;
    }

    public List<Examen> all() {
        return repo.findAll();
    }

    public List<Examen> byEtudiant(Long etudiantId) {
        return repo.findByEtudiantId(etudiantId);
    }

    public Examen create(Examen e) {
        e.setId(null);
        return repo.save(e);
    }

    public EtudiantDTO getEtudiant(Long id) {
        return etudiantClient.getEtudiant(id);
    }
}