package by.vadarod.homework.tools;

import by.vadarod.homework.dto.Patient;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Maper {
    public static Patient mapRowToPatient(ResultSet resultSet) throws SQLException {
        return new Patient(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3),
                resultSet.getString(4), resultSet.getShort(5), resultSet.getShort(6));
    }
}
