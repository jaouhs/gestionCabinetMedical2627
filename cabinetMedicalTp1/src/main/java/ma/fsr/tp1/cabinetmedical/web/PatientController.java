package ma.fsr.tp1.cabinetmedical.web;

import ma.fsr.tp1.cabinetmedical.model.Patient;
import ma.fsr.tp1.cabinetmedical.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @Autowired
    PatientService patientService;

    @GetMapping
    public List<Patient> listeDesPatients(){
        return patientService.listeDesPatients();
    }

    @PostMapping
    public Patient enregistrerUnPatient(@RequestBody Patient patient) {
        return patientService.enregistrerUnPatient(patient);
    }

    @GetMapping("/{idPatient}")
    public Patient recuprerUnPatient(@PathVariable Long idPatient) throws Exception {
        return patientService.recuprerUnPatient(idPatient);
    }

    @DeleteMapping("/{idPatient}")
    public void supprimerUnPatient(@PathVariable Long idPatient) {
        patientService.supprimerUnPatient(idPatient);
    }

}
