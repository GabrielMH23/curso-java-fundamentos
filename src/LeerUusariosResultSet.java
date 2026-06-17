import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LeerUusariosResultSet {
    public static void main(String[] args){
        String url = "jdbc:mysql://localhost:3306/practicas_java";
        String usuario = "root";
        String contrasena = "";

        try {
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);

            String instruccionSQL = "SELECT * FROM usuarios";
            PreparedStatement orden = conexion.prepareStatement(instruccionSQL);

            ResultSet registros = orden.executeQuery();

            while(registros.next()){
                String nombreUsuario = registros.getString("nombre");
                int edadUsuario = registros.getInt("edad");

                System.out.println("Nombre: " + nombreUsuario + ", Edad: " + edadUsuario);
            }

            conexion.close();

        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
