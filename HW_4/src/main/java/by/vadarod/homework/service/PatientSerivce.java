package by.vadarod.homework.service;

import by.vadarod.homework.dto.Patient;
import by.vadarod.homework.repository.PatientRepository;

import java.util.List;

public class PatientSerivce {
    public static int addService(String name, String surname, String diagnosis, short ward, short age){
        return PatientRepository.add(name, surname, diagnosis, ward, age);
    }

    public static int deleteService(int id){
        return PatientRepository.delete(id);
    }

    public static List<Patient> getAllPatientsService(){
        return PatientRepository.getAllPatients();
    }

    public static List<Patient>  getAllPatientsInWardService (short ward){
        return PatientRepository.getAllPatientsInWard(ward);
    }

    public static List<Patient>  getAllPatientsDiagnosisAgeService (String diagnosis, short age){
        return PatientRepository.getAllPatientsDiagnosisAge(diagnosis, age);
    }

    public static List<Patient>  getAllPatientsAgeOrderService (short age){
        return PatientRepository.getAllPatientsAgeOrder(age);
    }

    public static double  getMiddleAgeWardService (short ward){
        return PatientRepository.getMiddleAgeWard(ward);
    }

    public static int  getCountService (){
        return PatientRepository.getCount();
    }




}
