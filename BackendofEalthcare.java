 CREATE DATABASE ehealthcare;
USE ehealthcare;
CREATE TABLE patient (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    age INT,
    disease VARCHAR(100)
);
CREATE TABLE doctor (
    doctor_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    specialization VARCHAR(100),
    fee DOUBLE
);
CREATE TABLE appointment (
    appointment_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    doctor_id INT,
    appointment_date DATE,
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id)
);
INSERT INTO doctor (name, specialization, fee) VALUES
('Dr. Sharma', 'Cardiologist', 500),
('Dr. Mehta', 'Dermatologist', 400),
('Dr. Singh', 'Physician', 300);



// java + JDBC code

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ehealthcare",
                "root",
                "password"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}


Patients details code 

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientDAO {

    public static void addPatient(String name, int age, String disease) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO patient(name, age, disease) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, disease);

            ps.executeUpdate();
            System.out.println("Patient Added Successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


Fetch data of doctors 

import java.sql.*;

public class DoctorDAO {

    public static void viewDoctors() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM doctor");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("doctor_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("specialization") + " | ₹" +
                    rs.getDouble("fee")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


Backend code of Springboot;


spring.datasource.url=jdbc:mysql://localhost:3306/ehealthcare
spring.datasource.username=root
spring.datasource.password=password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
  
  
  //Patient entity
  
  import jakarta.persistence.*;

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int patientId;

    private String name;
    private int age;
    private String disease;

    // getters & setters
}

//Doctor entity

import jakarta.persistence.*;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int doctorId;

    private String name;
    private String specialization;
    private double fee;

    // getters & setters
}


//appoitment entity 


import jakarta.persistence.*;

@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int appointmentId;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Doctor doctor;
}
   
   
   
   // repository
   
   
   import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Integer> {}



public interface DoctorRepository extends JpaRepository<Doctor, Integer> {}


public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {}
