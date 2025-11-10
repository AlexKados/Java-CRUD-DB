import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProductCRUD {

	private static final String URL  = "jdbc:mysql://localhost:3306/shopdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
	private static final String USER = "root";
	private static final String PASS = "root"; 


    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            createProduct(con);
            readProducts(con);
            updateProduct(con);
            deleteProduct(con);

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void createProduct(Connection con) throws SQLException {
        String sql = "INSERT INTO products(stock, price, name, category) " +
                     "VALUES (50, 19.99, 'Chocolate Box', 'Sweets')";
        Statement st = con.createStatement();
        int rows = st.executeUpdate(sql);
        System.out.println("CREATE: " + rows + " product inserted.");
        st.close();
    }

    public static void readProducts(Connection con) throws SQLException {
        String sql = "SELECT * FROM products";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("READ: products table:");
        while (rs.next()) {
            int id = rs.getInt("id");
            int stock = rs.getInt("stock");
            double price = rs.getDouble("price");
            String name = rs.getString("name");
            String category = rs.getString("category");
            System.out.println(id + " | " + name + " | " + stock + " | " + price + " | " + category);
        }

        rs.close();
        st.close();
    }

    public static void updateProduct(Connection con) throws SQLException {
        String sql = "UPDATE products SET price=17.49 WHERE id=1";
        Statement st = con.createStatement();
        int rows = st.executeUpdate(sql);
        System.out.println("UPDATE: " + rows + " product updated.");
        st.close();
    }

    public static void deleteProduct(Connection con) throws SQLException {
        String sql = "DELETE FROM products WHERE id=1";
        Statement st = con.createStatement();
        int rows = st.executeUpdate(sql);
        System.out.println("DELETE: " + rows + " product deleted.");
        st.close();
    }
}
