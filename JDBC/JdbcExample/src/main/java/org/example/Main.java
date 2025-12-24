package org.example;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;
import java.sql.*;

class DatabaseConn {

    private static final String URL = "jdbc:postgresql://localhost:5432/AdvJava";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Root@123";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to the PostgreSQL database successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found. Add it to your classpath!");
            System.out.println(e);
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            System.out.println(e);
        }
        return conn;
    }
}

public class Main {

    public static void main(String[] args) {
        createStudentTable();
//        insertStudents();
//         retrieveStudents();
//        studentByNameAndEmail("Alice Johnson", "alice@example.com");

        retrieveWithCachedRowSet();
    }

    public static void createStudentTable() {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS student (
                id SERIAL PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                age INT,
                email VARCHAR(100) UNIQUE,
                course VARCHAR(50)
            );
            """;

        try (Connection conn = DatabaseConn.getConnection(); Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(createTableSQL);
            System.out.println("Student table created successfully!");

        } catch (SQLException e) {
            System.out.println("Error while creating the table!");
            System.out.println(e);
        }
    }

    public static void insertStudents() {
        String insertSQL = """
            INSERT INTO student (name, age, email, course)
            VALUES
                ('Alice Johnson', 20, 'alice@example.com', 'Computer Science'),
                ('Bob Smith', 22, 'bob@example.com', 'Information Technology'),
                ('Charlie Brown', 21, 'charlie@example.com', 'Software Engineering'),
                ('Diana White', 23, 'diana@example.com', 'Data Science')
            ON CONFLICT (email) DO NOTHING;
            """;

        try (Connection conn = DatabaseConn.getConnection(); Statement stmt = conn.createStatement()) {

            int rowsInserted = stmt.executeUpdate(insertSQL);
            System.out.println(rowsInserted + " rows inserted successfully!");

        } catch (SQLException e) {
            System.out.println("Error while inserting students!");
            System.out.println(e);
        }
    }

    public static void retrieveStudents() {
        String selectSQL = """
            SELECT * FROM student;
            """;

        try (Connection conn = DatabaseConn.getConnection(); Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE); ResultSet rs = stmt.executeQuery(selectSQL)) {

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String email = rs.getString("email");
                String course = rs.getString("course");

                System.out.println(id + " | " + name + " | " + age + " | " + email + " | " + course);
            }

            // ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY
//            rs.first();
//            System.out.println(rs.getString("name"));
//
//            rs.last();
//            System.out.println(rs.getString("name"));
//
//            rs.absolute(2);
//            System.out.println(rs.getString("name"));


            // ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE

            // Move the cursor to the first row
//            rs.first();
//
//            // Update the 'name' column value
//            rs.updateString("name", "Sudan");
//
//            // Commit the change to the database
//            rs.updateRow();

        } catch (SQLException e) {
            System.out.println("Error while retrieving students!");
            System.out.println(e);
        }
    }

    public static void studentByNameAndEmail(String name, String email) {
        String selectSQL = """
        SELECT * FROM student WHERE name = ? AND email = ?;
    """;

        try (Connection conn = DatabaseConn.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {

            // Set the parameters for ?
            pstmt.setString(1, name);
            pstmt.setString(2, email);

            try (ResultSet rs = pstmt.executeQuery()) {
                System.out.println("\n--- Student Records ---");
                boolean found = false;

                while (rs.next()) {
                    int id = rs.getInt("id");
                    int age = rs.getInt("age");
                    String course = rs.getString("course");

                    System.out.println(id + " | " + name + " | " + age + " | " + email + " | " + course);
                    found = true;
                }


                if (!found) {
                    System.out.println("Login failed");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error while retrieving student!");
            e.printStackTrace();
        }
    }




    public static void retrieveWithCachedRowSet(){
        String selectSQL = """
            SELECT * FROM student;
            """;

        try (Connection conn = DatabaseConn.getConnection();
             Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            // Create CachedRowSet and populate with ResultSet
            CachedRowSet crs = RowSetProvider.newFactory().createCachedRowSet();
            crs.populate(rs);

            // Connection can now be closed — crs holds the data
            conn.close();

            // we should reconnect to database for updating the row 
            if(crs.first()){
                crs.updateString("name", "Nishant");
                crs.updateRow();
            }

            System.out.println("\n--- Student Records (Using CachedRowSet) ---");
            while (crs.next()) {
                int id = crs.getInt("id");
                String name = crs.getString("name");
                int age = crs.getInt("age");
                String email = crs.getString("email");
                String course = crs.getString("course");

                System.out.println(id + " | " + name + " | " + age + " | " + email + " | " + course);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
