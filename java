import java.sql.*;
import java.sql.*;

public class MySQLConnectExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb"; // your database name
        String user = "root";
        String password = "yourpassword";

        try {
            // Step 1: Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database!");

            // Step 3: Create and execute query
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");

            // Step 4: Process results
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name"));
            }

            // Step 5: Close connection
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
CREATE TABLE product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    price DOUBLE,
    quantity INT
);
String query = "INSERT INTO product(name, price, quantity) VALUES (?, ?, ?)";
PreparedStatement ps = con.prepareStatement(query);
ps.setString(1, "Laptop");
ps.setDouble(2, 55000);
ps.setInt(3, 10);
ps.executeUpdate();
Statement stmt = con.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM product");
while (rs.next()) {
    System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getDouble("price"));
}
String query = "UPDATE product SET price=? WHERE id=?";
PreparedStatement ps = con.prepareStatement(query);
ps.setDouble(1, 60000);
ps.setInt(2, 1);
ps.executeUpdate();
String query = "DELETE FROM product WHERE id=?";
PreparedStatement ps = con.prepareStatement(query);
ps.setInt(1, 1);
ps.executeUpdate();
public class Student {
    private int id;
    private String name;
    private String course;

    // Constructors, getters, and setters
}
import java.sql.*;
import java.util.*;

public class StudentDAO {
    private Connection con;

    public StudentDAO(Connection con) {
        this.con = con;
    }

    public void addStudent(Student s) throws SQLException {
        String q = "INSERT INTO students(name, course) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(q);
        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.executeUpdate();
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getString("course")));
        }
        return list;
    }
}
import java.sql.*;
import java.util.*;

public class StudentController {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "yourpassword");
            StudentDAO dao = new StudentDAO(con);

            Student s1 = new Student();
            s1.setName("Payal");
            s1.setCourse("Computer Science");
            dao.addStudent(s1);

            List<Student> list = dao.getAllStudents();
            for (Student s : list) {
                System.out.println(s.getId() + " " + s.getName() + " " + s.getCourse());
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
