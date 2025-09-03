package dao;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Doctor;

public class DoctorDAO {

    public void addDoctor(Doctor doctor) {
        String query = "INSERT INTO doctors (name, age, gender, specialization, contact) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {

            statement.setString(1, doctor.getName());
            statement.setInt(2, doctor.getAge());
            statement.setString(3, doctor.getGender());
            statement.setString(4, doctor.getSpecialization());
            statement.setString(5, doctor.getContact());

            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Doctor added successfully!");
            }

        } catch (SQLException e) {
        }
    }

    // Method to retrieve all doctors
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String query = "SELECT * FROM doctors";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");
                String specialization = resultSet.getString("specialization");
                String contact = resultSet.getString("contact");

                Doctor doctor = new Doctor(name, age, gender, specialization, contact);
                doctors.add(doctor);
            }

        } catch (SQLException e) {
        }

        return doctors;
    }
}
