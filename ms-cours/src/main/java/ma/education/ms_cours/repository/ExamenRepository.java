package ma.education.ms_cours.repository;

import ma.education.ms_cours.entity.Examen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExamenRepository extends JpaRepository<Examen, Long> {
    List<Examen> findByEtudiantId(Long etudiantId);
}