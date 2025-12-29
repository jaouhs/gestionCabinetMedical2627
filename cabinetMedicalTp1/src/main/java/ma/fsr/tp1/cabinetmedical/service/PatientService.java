package ma.fsr.tp1.cabinetmedical.service;

import ma.fsr.tp1.cabinetmedical.model.Patient;
import ma.fsr.tp1.cabinetmedical.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    @Autowired
    PatientRepository patientRepository;

    //listez les patients
    public List<Patient> listeDesPatients(){
        return patientRepository.findAll();
    }
    //savePatient
    public Patient enregistrerUnPatient(Patient patient){
        return patientRepository.save(patient);
    }

    //get Patient
    public Patient recuprerUnPatient(Long idPatient) throws Exception {
        Optional<Patient> patient = patientRepository.findById(idPatient);
        if(patient.isEmpty()) {
            throw new Exception("Le patient n'existe pas");
        }
        return patient.get();
    }

    //delete Patient
    public void supprimerUnPatient(Long idPatient){
        Optional<Patient> patient = patientRepository.findById(idPatient);
        if(patient.isPresent()) {
            patientRepository.delete(patient.get());
        }
    }

}
