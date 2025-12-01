import java.util.ArrayList;

public class DoctorService {

    ArrayList<Doctor> doctors = new ArrayList<>();
    PatientService patientService;

    DoctorService(PatientService patientService){
        this.patientService = patientService;
    }

    void addDoctor(Doctor d){
        doctors.add(d);
    }

    Doctor getDoctorById(int id){
        for (Doctor d : doctors){
            if(d.id == id){
                return d;
            }
        }
        return null;
    }

    ArrayList<Doctor> getAllDoctors(){
        return doctors;
    }

    ArrayList<Patient> getPatientsOfDoctor(int doctorId){
        ArrayList<Patient> res = new ArrayList<>();
        for (Patient p : patientService.getAllPatients()){
            if (p.doctorId == doctorId){
                res.add(p);
            }
        }
        return res;
    }
}
