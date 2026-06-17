import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ActualizarUsuarioUpdate {
    public static void main(String[] args){
        String url = "jdbc:mysql://localhost:3306/practicas_java";
        String usuario = "root";
        String contrasena = "";

        try {
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);

            String instruccionSQL = "UPDATE usuarios SET edad = 35 WHERE nombre = 'Gabriel'";
            PreparedStatement orden = conexion.prepareStatement(instruccionSQL);

            orden.executeUpdate();

            System.out.println("!La edad de Gabriel ha sido actualizada con éxito¡");

            conexion.close();

        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
