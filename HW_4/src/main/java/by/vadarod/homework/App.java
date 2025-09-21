package by.vadarod.homework;

import by.vadarod.homework.dto.Patient;
import by.vadarod.homework.service.PatientSerivce;

import java.util.List;


public class App 
{
    public static void main( String[] args )
    {
        System.out.println("№ 5");
        System.out.println(PatientSerivce.addService("Jon", "Dowe", "Insult", (short) 4, (short) 42));
        System.out.println("====================================================================");

        System.out.println("№ 6");
        System.out.println(PatientSerivce.deleteService(6));
        System.out.println("====================================================================");

        System.out.println("№ 7.1");
        List<Patient> allPatients = PatientSerivce.getAllPatientsService();

        for (Patient patient : allPatients) {
            System.out.println(patient.id + "   " + patient.name + "   " + patient.surname + "   " + patient.age);
        }
        System.out.println("====================================================================");

        System.out.println("№ 7.2");
        List<Patient> allPatientsWard = PatientSerivce.getAllPatientsInWardService((short) 4);

        for (Patient patient : allPatientsWard) {
            System.out.println(patient.id + "   " + patient.name + "   " + patient.surname + "   " + patient.age);
        }
        System.out.println("====================================================================");

        System.out.println("№ 7.3");
        List<Patient> allPatientsWardAge = PatientSerivce.getAllPatientsDiagnosisAgeService("Infarkt", (short) 35);

        for (Patient patient : allPatientsWardAge) {
            System.out.println(patient.id + "   " + patient.name + "   " + patient.surname + "   " + patient.age);
        }
        System.out.println("====================================================================");

        System.out.println("№ 7.4");
        List<Patient> allPatientsAgeOrder = PatientSerivce.getAllPatientsAgeOrderService( (short) 35);

        for (Patient patient : allPatientsAgeOrder) {
            System.out.println(patient.id + "   " + patient.name + "   " + patient.surname + "   " + patient.age);
        }
        System.out.println("====================================================================");

        System.out.println("№ 7.5");

        System.out.println(PatientSerivce.getMiddleAgeWardService((short) 1));
        System.out.println("====================================================================");

        System.out.println("№ 7.6");

        System.out.println(PatientSerivce.getCountService());
        System.out.println("====================================================================");
    }

}
