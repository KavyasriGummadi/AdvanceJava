import java.sql.*;

public class RetrieveEmployeeRecordsExample1
{
   public static void main(String[] args)
   {
      Connection con = null;
      Statement stmt = null;
      ResultSet rs = null;

      try
      {
         Driver d = new oracle.jdbc.driver.OracleDriver();
         DriverManager.registerDriver(d);
         con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "fp5", "welcome***");
         stmt = con.createStatement();
         rs = stmt.executeQuery("select * from employee");
         
         System.out.println("---------------------------------");
         System.out.println("eno\tename\tgender\tsalary");
         System.out.println("---------------------------------");

         while(rs.next())
         {
            System.out.print(rs.getInt("eno") + "\t");
            System.out.print(rs.getString("ename")  + "\t");
            System.out.print(rs.getString("gender") + "\t");
            System.out.println(rs.getDouble("salary"));
         }

         System.out.println("---------------------------------");
      }
      catch(SQLException e)
      {
         e.printStackTrace();
      } 
      finally
      {
         try
         {
            if(rs != null) {
              rs.close();
            }
           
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