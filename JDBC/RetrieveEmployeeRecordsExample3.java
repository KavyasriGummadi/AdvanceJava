import java.sql.*;

public class RetrieveEmployeeRecordsExample3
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
         con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "fp5", "welcome1");
         stmt = con.createStatement();
         rs = stmt.executeQuery("select eno, ename from employee");

         while(rs.next())
         {
            System.out.print(rs.getInt("eno") + "\t");
            System.out.println(rs.getString("ename"));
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