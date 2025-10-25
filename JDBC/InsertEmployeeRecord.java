import java.sql.*;

public class InsertEmployeeRecord
{
   public static void main(String[] args) throws SQLException
   {
      Driver d = new oracle.jdbc.driver.OracleDriver();
      DriverManager.registerDriver(d);

      Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "fp5", "welcome***");

      Statement stmt = con.createStatement();

      int n = stmt.executeUpdate("insert into employee values(1, 'ravi', 'm', 1000.0)");

      if(n > 0) {
        System.out.println("record is inserted");
      }else {
        System.out.println("record is not inserted");
      }

      stmt.close();
      con.close();
   }
}