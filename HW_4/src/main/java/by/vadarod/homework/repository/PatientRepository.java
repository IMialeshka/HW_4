package by.vadarod.homework.repository;

import by.vadarod.homework.dto.Patient;
import by.vadarod.homework.tools.ConnectionToPg;
import by.vadarod.homework.tools.Maper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientRepository {
public static int add(String name, String surname, String diagnosis, short ward, short age) {
    if (ward < 1 || age < 0) {
        throw new RuntimeException("Ошибка исходных даных");
    }
    Connection myConnection;
    PreparedStatement myPreparedStatement;
    try {
        myConnection = ConnectionToPg.getConnection();
        myPreparedStatement = myConnection.prepareStatement("insert into public.patients (name, surname, diagnosis, ward, age) values (?,?,?,?,?)");
        myPreparedStatement.setString(1, name);
        myPreparedStatement.setString(2, surname);
        myPreparedStatement.setString(3, diagnosis);
        myPreparedStatement.setInt(4, ward);
        myPreparedStatement.setInt(5, age);
        int result = myPreparedStatement.executeUpdate();
        myConnection.close();
        return result;
    } catch (SQLException e) {
        throw new RuntimeException("Ошибка SQl: " + e);
    }

}

public static int delete(int id) {
    Connection myConnection;
    PreparedStatement myPreparedStatement;
    try {
        myConnection = ConnectionToPg.getConnection();
        myPreparedStatement = myConnection.prepareStatement("DELETE FROM public.patients WHERE \"Id\" = ?");
        myPreparedStatement.setInt(1, id);
        int result = myPreparedStatement.executeUpdate();
        myConnection.close();
        return result;
    } catch (SQLException e) {
        throw new RuntimeException("Ошибка SQl: " + e);
    }
}

public static List<Patient> getAllPatients() {
    Connection myConnection;
    Statement myStatement;
    List<Patient> patients = new ArrayList<>();
    try {
        myConnection = ConnectionToPg.getConnection();
        myStatement = myConnection.createStatement();
        ResultSet resultSet = myStatement.executeQuery("select * from  public.patients");
        while (resultSet.next()) {
            patients.add(Maper.mapRowToPatient(resultSet));
        }
        myConnection.close();
    } catch (SQLException e) {
        throw new RuntimeException("Ошибка SQl: " + e);
    }
    return patients;
}

public static List<Patient> getAllPatientsInWard(short ward) {
        Connection myConnection;
        PreparedStatement myPreparedStatement;
        List<Patient> patients = new ArrayList<>();
        try {
            myConnection = ConnectionToPg.getConnection();
            myPreparedStatement = myConnection.prepareStatement("select * from  public.patients where ward = ?");
            myPreparedStatement.setShort(1, ward);
            ResultSet resultSet = myPreparedStatement.executeQuery();
            while (resultSet.next()) {
                patients.add(Maper.mapRowToPatient(resultSet));
            }
            myConnection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка SQl: " + e);
        }
        return patients;
    }

public static List<Patient> getAllPatientsDiagnosisAge(String diagnosis, short age) {
    Connection myConnection;
    PreparedStatement myPreparedStatement;
    List<Patient> patients = new ArrayList<>();
    try {
        myConnection = ConnectionToPg.getConnection();
        myPreparedStatement = myConnection.prepareStatement("select * from  public.patients where diagnosis = ? and age > ?");
        myPreparedStatement.setString(1, diagnosis);
        myPreparedStatement.setShort(2, age);
        ResultSet resultSet = myPreparedStatement.executeQuery();
        while (resultSet.next()) {
            patients.add(Maper.mapRowToPatient(resultSet));
        }
        myConnection.close();
    } catch (SQLException e) {
        throw new RuntimeException("Ошибка SQl: " + e);
    }
    return patients;
}

    public static List<Patient> getAllPatientsAgeOrder(short age) {
        Connection myConnection;
        PreparedStatement myPreparedStatement;
        List<Patient> patients = new ArrayList<>();
        try {
            myConnection = ConnectionToPg.getConnection();
            myPreparedStatement = myConnection.prepareStatement("select * from  public.patients where age > ? order by age desc");
            myPreparedStatement.setShort(1, age);
            ResultSet resultSet = myPreparedStatement.executeQuery();
            while (resultSet.next()) {
                patients.add(Maper.mapRowToPatient(resultSet));
            }
            myConnection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка SQl: " + e);
        }
        return patients;
    }

    public static double getMiddleAgeWard(short ward) {
        Connection myConnection;
        PreparedStatement myPreparedStatement;
        double middleAge = 0.0;
        try {
            myConnection = ConnectionToPg.getConnection();
            myPreparedStatement = myConnection.prepareStatement("select round(sum(age)*1.0/count(age), 4) from  public.patients where ward = ?");
            myPreparedStatement.setShort(1, ward);
            ResultSet resultSet = myPreparedStatement.executeQuery();
            while (resultSet.next()) {
                middleAge = resultSet.getDouble(1);
            }
            myConnection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка SQl: " + e);
        }
        return middleAge;
    }

    public static int getCount() {
        Connection myConnection;
        Statement myStatement;
        int count = 0;
        try {
            myConnection = ConnectionToPg.getConnection();
            myStatement = myConnection.createStatement();
            ResultSet resultSet = myStatement.executeQuery("select count(*) from  public.patients");
            while (resultSet.next()) {
                count = resultSet.getInt(1);
            }
            myConnection.close();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка SQl: " + e);
        }
        return count;
    }
}
