import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConexionBD {
    public static void main(String[] args){
        String url = "jdbc:mysql://localhost:3306/practicas_java";
        String usuario = "root";
        String contrasena = "";

        try {
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("¡Conexión exitosa con la base de datos!");

            String insertarSQL = "INSERT INTO usuarios (nombre, edad) VALUES ('Gabriel', 34)";
            PreparedStatement insertar = conexion.prepareStatement(insertarSQL);
            insertar.executeUpdate();
            System.out.println("¡El usuario Gabriel se registro exitosamente!");

            String seleccionSQL = "SELECT nombre, edad FROM usuarios";
            PreparedStatement seleccionar = conexion.prepareStatement(seleccionSQL);
            ResultSet registros = seleccionar.executeQuery();

            while(registros.next()){
                String nombreUsuario = registros.getString("nombre");
                int edadUsuario = registros.getInt("edad");

                System.out.println("Usuario: " + nombreUsuario + ", Edad: " + edadUsuario);
            }

            conexion.close();

        } catch (Exception e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }
}
