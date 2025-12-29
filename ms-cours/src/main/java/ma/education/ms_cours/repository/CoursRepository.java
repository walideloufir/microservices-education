package ma.education.ms_cours.repository;

import ma.education.ms_cours.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursRepository extends JpaRepository<Cours, Long> {}