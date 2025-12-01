import java.util.ArrayList;

public class PatientService {

    ArrayList<Patient> patients = new ArrayList<>();

    void addPatient(Patient p){
        patients.add(p);
    }

    void removePatient(int id){
        for (int i=0;i<patients.size();i++){
            if(patients.get(i).id == id){
                patients.remove(i);
                return;
            }
        }
    }

    Patient getPatientById(int id){
        for(Patient p : patients){
            if(p.id == id){
                return p;
            }
        }
        return null;
    }

    Patient getPatientByName(String name){
        for (Patient p : patients){
            String temp = p.name.toLowerCase();
            if(temp.equals(name.toLowerCase())){
                return p;
            }
        }
        return null;
    }

    ArrayList<Patient> getAllPatients(){
        return patients;
    }

    void assignDoctor(int patientId, int doctorId){
        Patient p = getPatientById(patientId);
        if(p == null){
            System.out.println("Patient not found");
            return;
        }
        p.doctorId = doctorId;
    }
}
