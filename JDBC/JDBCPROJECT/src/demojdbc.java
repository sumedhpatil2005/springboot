import java.sql.*;
public class demojdbc {
    public static void main(String[] args) throws Exception{
        String url = "jdbc:postgresql://localhost:5432/Demo";
        String uname = "postgres";
         String pass = "0000";
//         String sql = "select * from student";
//        String sql = "insert into student values(9,'aditya','TE')";
//          String sql = "update student set name='akash' where sid = 3";
        String sql = "delete  from student where sid = 3";
//        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);

        System.out.println("Connection Established");
        Statement st = con.createStatement();
//        ResultSet rs = st.executeQuery(sql);

//        while(rs.next()){
//            System.out.print(rs.getInt(1)+" - ");
//            System.out.print(rs.getString(2)+" - ");
//            System.out.println(rs.getString(3)+ " - ");
//        }
        boolean status = st.execute(sql);
        System.out.println(status);
        con.close();
        System.out.println("Connection closed ");
    }
}
