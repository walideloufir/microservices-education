package ma.education.ms_etudiants.repository;

import ma.education.ms_etudiants.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
