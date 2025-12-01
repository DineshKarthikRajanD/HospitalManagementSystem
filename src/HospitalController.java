import java.util.ArrayList;
import java.util.Scanner;

public class HospitalController {

    Scanner ob = new Scanner(System.in);
    PatientService patientService = new PatientService();
    DoctorService doctorService = new DoctorService(patientService);

    void menu(){
        while (true){
            int choice = ob.nextInt();
            ob.nextLine();
            switch (choice){
                case 1: addPatientMenu(); break;
                case 2: removePatientMenu(); break;
                case 3: getPatientByIdMenu(); break;
                case 4: getPatientByNameMenu(); break;
                case 5: addDoctorMenu(); break;
                case 6: assignDoctorMenu(); break;
                case 7: getAllPatientsMenu(); break;
                case 8: getDoctorByIdMenu(); break;
                case 9: getAllDoctorsMenu(); break;
                case 10:getDoctorPatientsMenu(); break;
                case 11:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid Input");
            }
        }
    }

    void addPatientMenu(){
        int id = ob.nextInt();
        ob.nextLine();
        String name = ob.nextLine();
        int age = ob.nextInt();
        ob.nextLine();
        String disease = ob.nextLine();
        Patient p = new Patient(id, name, age, disease);
        patientService.addPatient(p);
        System.out.println("Patient Added Successfully");
    }

    void removePatientMenu(){
        int id = ob.nextInt();
        ob.nextLine();
        patientService.removePatient(id);
        System.out.println("Patient removed Successfully");
    }

    void getPatientByIdMenu(){
        int id = ob.nextInt();
        ob.nextLine();
        Patient p = patientService.getPatientById(id);
        if(p != null){
            System.out.println(p.id + " " + p.name + " " + p.age + " " + p.disease);
        }
        else {
            System.out.println("Not Found");
        }
    }

    void getPatientByNameMenu(){
        String name = ob.nextLine();
        Patient p = patientService.getPatientByName(name);
        if(p != null){
            System.out.println(p.id + " " + p.name + " " + p.age + " " + p.disease);
        }
        else {
            System.out.println("Not Found");
        }
    }

    void addDoctorMenu(){
        int id = ob.nextInt();
        ob.nextLine();
        String name = ob.nextLine();
        String specialization = ob.nextLine();
        Doctor d = new Doctor(id, name, specialization);
        doctorService.addDoctor(d);
        System.out.println("Doctor Added Successfully");
    }

    void assignDoctorMenu(){
        int pid = ob.nextInt();
        ob.nextLine();
        int did = ob.nextInt();
        ob.nextLine();
        patientService.assignDoctor(pid,did);
    }

    void getAllPatientsMenu(){
        ArrayList<Patient> patients = patientService.getAllPatients();
        for (Patient p : patients){
            System.out.println(p.id + " " + p.name + " " + p.age + " " + p.disease);
        }
    }

    void getDoctorByIdMenu(){
        int id = ob.nextInt();
        ob.nextLine();
        Doctor d = doctorService.getDoctorById(id);
        if(d != null){
            System.out.println(d.id + " " + d.name + " " + d.specialization);
        }
        else {
            System.out.println("Not Found");
        }
    }

    void getAllDoctorsMenu(){
        ArrayList<Doctor> doctors = doctorService.getAllDoctors();
        for (Doctor d : doctors){
            System.out.println(d.id + " " + d.name + " " + d.specialization);
        }
    }

    void getDoctorPatientsMenu(){
        int id = ob.nextInt();
        ob.nextLine();
        ArrayList<Patient> list = doctorService.getPatientsOfDoctor(id);
        if (list.isEmpty()){
            System.out.println("No Patient found");
            return;
        }
        for (Patient p : list){
            System.out.println(p.id + " " + p.name + " " + p.age + " " + p.disease);
        }
    }
}
