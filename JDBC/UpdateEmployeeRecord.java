import java.sql.*;

public class UpdateEmployeeRecord
{
   public static void main(String[] args)
   {
      Connection con = null;
      Statement stmt = null;

      try
      {
         Driver d = new oracle.jdbc.driver.OracleDriver();
         DriverManager.registerDriver(d);
         con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "fp5", "welcome***");
         stmt = con.createStatement();
         int n = stmt.executeUpdate("update employee set salary = 6200 where eno = 6");
         if(n > 0) {
            System.out.println("record is updated");
         }else {
            System.out.println("record is not updated");
         }
      }
      catch(SQLException e)
      {
         e.printStackTrace();
      }
      finally
      {
         try
         {
            if(stmt != null) {
              stmt.close();
            }

            if(con != null) {
              con.close();
            }
         }
         catch(SQLException e) {}
      } 
   }
}