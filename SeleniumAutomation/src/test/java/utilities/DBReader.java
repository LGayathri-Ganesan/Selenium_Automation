package utilities;
import org.testng.*;
import java.sql.*;



public class DBReader {

    public static Connection con = null;

    //Implemented to create connection with DataBase
    public static Connection createConnection() {
        System.out.println("Entering Create Connection_1");
        try {
            System.out.println("Entering Create Connection_2");
            String server=ConfigReader.getDbServer();
            String database=ConfigReader.getDbName();
            String userName=ConfigReader.getDbUserName();
            String password=ConfigReader.getDbUserPassword();
            String url = "jdbc:mysql://"+server+"/"+database+"?useSSL=true";
            System.out.println(url);
            con = DriverManager.getConnection(url,userName,password);

            System.out.println("Connection Successfull");
        }
        catch(Exception e) {
            System.out.println("Entering Create Connection Exception");
            e.printStackTrace();
            Assert.fail("DataBase connection could not be established");
        }
        return con;
    }

    public static ResultSet QueryResult (String query) {
        System.out.println(" query "+query);
        ResultSet rs = null;
        try {
            // create the java statement

            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);

            // execute the query, and get a java resultset
            rs = st.executeQuery(query);
        }
        catch(Exception e) {
            System.out.println("QUERY "+query);
            System.err.println("Got an exception! ");
            System.err.println(e.getMessage());
            e.printStackTrace();
        }

        return rs;
    }

    public static void UpdateQuery (String query) {              //This function is used for Update Query

        try {
            // create the java statement
            Statement st = con.createStatement();

            // execute the query, and get a java resultset
            st.executeUpdate(query);
        }
        catch(Exception e) {
            System.out.println("QUERY "+query);
            System.err.println("Got an exception! ");
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
        //System.out.println(rs.getColumnName(1));

    }

}