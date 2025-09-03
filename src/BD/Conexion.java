
package BD;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection getConexion(){
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/proyector6", "root", "");
            System.out.println("Conexion exitante");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return conexion;
    }
}
