import java.sql.*;

public class DeleteEmployeeRecord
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
         int n = stmt.executeUpdate("delete from employee where eno = 6");
         if(n > 0) {
            System.out.println("record is deleted");
         }else {
            System.out.println("record is not deleted");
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