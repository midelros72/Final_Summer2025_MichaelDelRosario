package application;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;

public class DatabaseService {

    private static final String URL =
            "jdbc:mysql://localhost:3306/EmploymentDB";
    private static final String USER = "root";
    private static final String PASS = "admin123";

    public static void insertApplication(
    		        String fullName,
    		        String address,
    		        String contact,
    		        String email,
    		        String education,
    		        String gender,
    		        LocalDate dateAvailable,
    		        String position,
    		        BigDecimal salary,
    		        String authorized,
    		        String relatives,
    		        String explanation
    		) {

    		    String applicantSQL =
    		        "INSERT INTO ApplicantTable (full_name, address, contact_number, email, education, gender) " +
    		        "VALUES (?, ?, ?, ?, ?, ?)";

    		    String employmentSQL =
    		        "INSERT INTO EmploymentTable (date_available, desired_position, desired_salary, legally_authorized, relatives_working, explanation) " +
    		        "VALUES (?, ?, ?, ?, ?, ?)";

    		    String applicationSQL =
    		        "INSERT INTO EmploymentApplication (applicant_id, employment_id) VALUES (?, ?)";

    		    try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {

    		        conn.setAutoCommit(false);

    		        // ----- Applicant -----
    		        PreparedStatement psApplicant =
    		            conn.prepareStatement(applicantSQL, Statement.RETURN_GENERATED_KEYS);
    		        psApplicant.setString(1, fullName);
    		        psApplicant.setString(2, address);
    		        psApplicant.setString(3, contact);
    		        psApplicant.setString(4, email);
    		        psApplicant.setString(5, education);
    		        psApplicant.setString(6, gender);
    		        psApplicant.executeUpdate();

    		        ResultSet rsApplicant = psApplicant.getGeneratedKeys();
    		        rsApplicant.next();
    		        int applicantId = rsApplicant.getInt(1);

    		        // ----- Employment -----
    		        PreparedStatement psEmployment =
    		            conn.prepareStatement(employmentSQL, Statement.RETURN_GENERATED_KEYS);
    		        psEmployment.setDate(1, Date.valueOf(dateAvailable));
    		        psEmployment.setString(2, position);
    		        psEmployment.setBigDecimal(3, salary);
    		        psEmployment.setBoolean(4, authorized.equalsIgnoreCase("Yes"));
    		        psEmployment.setBoolean(5, relatives.equalsIgnoreCase("Yes"));
    		        psEmployment.setString(6, explanation);
    		        psEmployment.executeUpdate();

    		        ResultSet rsEmployment = psEmployment.getGeneratedKeys();
    		        rsEmployment.next();
    		        int employmentId = rsEmployment.getInt(1);

    		        // ----- Link Table -----
    		        PreparedStatement psApplication =
    		            conn.prepareStatement(applicationSQL);
    		        psApplication.setInt(1, applicantId);
    		        psApplication.setInt(2, employmentId);
    		        psApplication.executeUpdate();

    		        conn.commit();

    		    } catch (Exception e) {
    		        e.printStackTrace();
    		    }
    		}

}
