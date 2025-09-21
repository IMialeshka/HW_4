package by.vadarod.homework.dto;

public class Patient {
    public int  id;
    public String name;
    public String surname;
    public String diagnosis;
    public short ward;
    public short age;

    public Patient(String name, String surname, String diagnosis, short ward, short age) {
        this.name = name;
        this.surname = surname;
        this.diagnosis = diagnosis;
        this.ward = ward;
        this.age = age;
    }

    public Patient(int id, String name, String surname, String diagnosis, short ward, short age) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.diagnosis = diagnosis;
        this.ward = ward;
        this.age = age;
    }
}
