import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CustomerCRUD {

    static final String URL  = "jdbc:mysql://localhost:3306/shopdb?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = "root";   

    public static void main(String[] args) {

        try {
          
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con = DriverManager.getConnection(URL, USER, PASS);

          
            createCustomer(con);
            readCustomers(con);
            updateCustomer(con);
            deleteCustomer(con);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void createCustomer(Connection con) throws SQLException {
        String sql = "INSERT INTO customers(age, credit_limit, name, city) " +
                     "VALUES (21, 1500, 'Alex', 'Oradea')";
        Statement st = con.createStatement();
        int rows = st.executeUpdate(sql);
        System.out.println("CREATE: " + rows + " customer inserted.");
        st.close();
    }

    public static void readCustomers(Connection con) throws SQLException {
        String sql = "SELECT * FROM customers";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("READ: customers table:");
        while (rs.next()) {
            int id = rs.getInt("id");
            int age = rs.getInt("age");
            double credit = rs.getDouble("credit_limit");
            String name = rs.getString("name");
            String city = rs.getString("city");
            System.out.println(id + " | " + name + " | " + age + " | " + credit + " | " + city);
        }

        rs.close();
        st.close();
    }

    public static void updateCustomer(Connection con) throws SQLException {      
        String sql = "UPDATE customers SET city='Bucuresti', credit_limit=2000 WHERE id=1";
        Statement st = con.createStatement();
        int rows = st.executeUpdate(sql);
        System.out.println("UPDATE: " + rows + " customer updated.");
        st.close();
    }

    public static void deleteCustomer(Connection con) throws SQLException {
        String sql = "DELETE FROM customers WHERE id=1";
        Statement st = con.createStatement();
        int rows = st.executeUpdate(sql);
        System.out.println("DELETE: " + rows + " customer deleted.");
        st.close();
    }
}
