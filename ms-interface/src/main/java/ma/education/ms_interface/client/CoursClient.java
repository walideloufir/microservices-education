package ma.education.ms_interface.client;

import ma.education.ms_interface.dto.CoursDTO;
import ma.education.ms_interface.dto.ExamenDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "MS-COURS")
public interface CoursClient {

    // ---- Cours (CRUD)
    @GetMapping("/cours")
    List<CoursDTO> allCours();

    @GetMapping("/cours/{id}")
    CoursDTO coursById(@PathVariable("id") Long id);

    @PostMapping("/cours")
    CoursDTO createCours(@RequestBody CoursDTO c);

    @PutMapping("/cours/{id}")
    CoursDTO updateCours(@PathVariable("id") Long id, @RequestBody CoursDTO c);

    @DeleteMapping("/cours/{id}")
    void deleteCours(@PathVariable("id") Long id);

    // ---- Examens (CRUD)
    @GetMapping("/cours/examens/etudiant/{etudiantId}")
    List<ExamenDTO> examensParEtudiant(@PathVariable("etudiantId") Long etudiantId);

    @GetMapping("/cours/examens/{id}")
    ExamenDTO examenById(@PathVariable("id") Long id);

    @PostMapping("/cours/examens")
    ExamenDTO createExamen(@RequestBody ExamenDTO examen);

    @PutMapping("/cours/examens/{id}")
    ExamenDTO updateExamen(@PathVariable("id") Long id, @RequestBody ExamenDTO examen);

    @DeleteMapping("/cours/examens/{id}")
    void deleteExamen(@PathVariable("id") Long id);
}