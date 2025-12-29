package ma.education.ms_interface.client;

import ma.education.ms_interface.dto.EtudiantDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "MS-ETUDIANTS")
public interface EtudiantClient {

    @GetMapping("/etudiants")
    List<EtudiantDTO> all();

    @GetMapping("/etudiants/{id}")
    EtudiantDTO byId(@PathVariable("id") Long id);

    @PostMapping("/etudiants")
    EtudiantDTO create(@RequestBody EtudiantDTO e);

    @PutMapping("/etudiants/{id}")
    EtudiantDTO update(@PathVariable("id") Long id, @RequestBody EtudiantDTO e);

    @DeleteMapping("/etudiants/{id}")
    void delete(@PathVariable("id") Long id);
}