import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO employee VALUES(?,?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, e.getEmpId());
            ps.setString(2, e.getEmpName());
            ps.setString(3, e.getDepartment());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getEmail());
            ps.setString(6, e.getCity());

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Employee Added Successfully");

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void viewAllEmployees() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM employee";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("emp_id")+" "+
                        rs.getString("emp_name")+" "+
                        rs.getString("department")+" "+
                        rs.getDouble("salary")+" "+
                        rs.getString("email")+" "+
                        rs.getString("city"));
            }

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void searchEmployee(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM employee WHERE emp_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("ID : "+rs.getInt("emp_id"));
                System.out.println("Name : "+rs.getString("emp_name"));
                System.out.println("Department : "+rs.getString("department"));
                System.out.println("Salary : "+rs.getDouble("salary"));
                System.out.println("Email : "+rs.getString("email"));
                System.out.println("City : "+rs.getString("city"));

            } else {
                System.out.println("Employee Not Found");
            }

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void updateEmployee(Employee e) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE employee SET emp_name=?,department=?,email=?,city=? WHERE emp_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1,e.getEmpName());
            ps.setString(2,e.getDepartment());
            ps.setString(3,e.getEmail());
            ps.setString(4,e.getCity());
            ps.setInt(5,e.getEmpId());

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Employee Updated Successfully");

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void updateSalary(int id,double salary) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE employee SET salary=? WHERE emp_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setDouble(1,salary);
            ps.setInt(2,id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Salary Updated Successfully");

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM employee WHERE emp_id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1,id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Employee Deleted Successfully");

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void displayByDepartment(String dept) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM employee WHERE department=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1,dept);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("emp_id")+" "+
                        rs.getString("emp_name")+" "+
                        rs.getDouble("salary"));
            }

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void highestPaidEmployee() {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM employee ORDER BY salary DESC LIMIT 1";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                        rs.getString("emp_name")
                        +" Salary : "
                        +rs.getDouble("salary"));
            }

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void averageSalary() {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT AVG(salary) avg_salary FROM employee";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Average Salary : "
                        +rs.getDouble("avg_salary"));
            }

            con.close();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}