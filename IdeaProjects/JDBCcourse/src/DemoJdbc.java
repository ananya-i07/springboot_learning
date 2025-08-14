import java.sql.*;//1

/*
1.import package
2.load and register driver
3.create connection
4.create statement
5.execute statement
6.process the result
7.close
 */

public class DemoJdbc {
    public static void main(String[] args) {

        String url="jdbc:postgresql://localhost:5432/demo";
        String uname="postgres";
        String pass="#sitaram";
       // String sql="Select * from people";

        try {
            Class.forName("org.postgresql.Driver");//2
            Connection con=DriverManager.getConnection(url,uname,pass);//3
            System.out.println("Connetion Established");
            Statement st=con.createStatement();//4
            boolean status=st.execute("UPDATE people SET name='raj',age = 25, status = 'inactive' WHERE id = 6");//(to insert/alter data)
            ResultSet rs = st.executeQuery("Select * from people");//5 (when you want data)
            while(rs.next()){//6
                System.out.print(rs.getInt(1)+" : ");
                System.out.print(rs.getString(2)+" : ");
                System.out.print(rs.getInt(3)+" : ");
                System.out.println(rs.getString(4));
            }
            con.close();//7
            System.out.println("Connection Closed");
            System.out.println(status);
        }catch(Exception e) {
            System.out.println(e);
        }

    }
}
