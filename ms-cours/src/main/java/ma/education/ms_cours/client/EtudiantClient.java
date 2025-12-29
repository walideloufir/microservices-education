package ma.education.ms_cours.client;

import ma.education.ms_cours.dto.EtudiantDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MS-ETUDIANTS")
public interface EtudiantClient {

    @GetMapping("/etudiants/{id}")
    EtudiantDTO getEtudiant(@PathVariable("id") Long id);
}