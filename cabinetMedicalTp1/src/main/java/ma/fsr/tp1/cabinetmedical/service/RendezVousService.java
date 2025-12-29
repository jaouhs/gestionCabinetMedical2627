package ma.fsr.tp1.cabinetmedical.service;

import ma.fsr.tp1.cabinetmedical.model.Medecin;
import ma.fsr.tp1.cabinetmedical.model.Patient;
import ma.fsr.tp1.cabinetmedical.model.RendezVous;
import ma.fsr.tp1.cabinetmedical.repository.MedecinRepository;
import ma.fsr.tp1.cabinetmedical.repository.PatientRepository;
import ma.fsr.tp1.cabinetmedical.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RendezVousService {

    @Autowired
    RendezVousRepository rendezVousRepository;

    @Autowired
    MedecinRepository medecinRepository;

    @Autowired
    PatientRepository patientRepository;
    //listez les rendezvous
    public List<RendezVous> listeDesRendezvous() {
        return rendezVousRepository.findAll();
    }

    //listez les rendezvous d'un patient donné
    public List<RendezVous> listeDesRendezvousParPatient(Long idPatient) {
        return rendezVousRepository.findByPatientId(idPatient);
    }

    //listez les rendezvous d'un medecin donné
    public List<RendezVous> listeDesRendezvousParMedecin(Long idMedecin) {
        return rendezVousRepository.findByMedecinId(idMedecin);
    }

    //enregistrer un rendezvous
            // 1* il faut verifier que le creneau est disponible
            // 2* il faut verifier que le medecin existe
            // 3* il faut verifier que le patient existe
    public RendezVous enregistrerUnRendezVous1(RendezVous rendezVous){
        Optional<RendezVous> rendezVousDB = rendezVousRepository.findByDateRdv(rendezVous.getDateRdv());
        if (rendezVousDB.isEmpty()) {
            Optional<Medecin> medecin= medecinRepository.findById(rendezVous.getMedecin().getId());
            if(medecin.isPresent()) {
                Optional<Patient>  patient = patientRepository.findById(rendezVous.getPatient().getId());
                if(patient.isPresent()) {
                    return rendezVousRepository.save(rendezVous);
                }
            }
        }
        return null;
    }

    public RendezVous enregistrerUnRendezVous2(RendezVous rendezVous) throws Exception {
        Optional<RendezVous> rendezVousDB = rendezVousRepository.findByDateRdv(rendezVous.getDateRdv());
        if (rendezVousDB.isPresent()) {
            throw new Exception("Le RDV est pris par un patient");
        }
        Optional<Medecin> medecin= medecinRepository.findById(rendezVous.getMedecin().getId());
        if(medecin.isEmpty()) {
            throw new Exception("Le medecin n'existe pas");
        }
        Optional<Patient>  patient = patientRepository.findById(rendezVous.getPatient().getId());
        if(patient.isEmpty()) {
            throw new Exception("Le patient n'existe pas");
        }

        return rendezVousRepository.save(rendezVous);
    }

    //recuprer un rendezvous

    //supprimer un rendezvous


}
