package packageClass;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmpleadoDAO {

    //Instancia de la clase con la conexión a la base de datos
    private ConexionBD conexion;

    public EmpleadoDAO() {
        conexion = new ConexionBD();
    }

    //Metodo para insertar con preparedStatement
    public void insertarEmpleado(String nombre, String departamento) {
        String insert = "INSERT INTO empleados(nombre, departamento) VALUES (?, ?)";

        try {
            PreparedStatement preparedStmt = conexion.conn.prepareStatement(insert);
            preparedStmt.setString(1, nombre);
            preparedStmt.setString(2, departamento);
            preparedStmt.executeUpdate();
            
            preparedStmt.close();
        } catch (SQLException ex) {
            throw new RuntimeException("Error al insertar empleado", ex);
        }

    }

    //Método para listar todos los empleados con un SELECT simple
    public ResultSet listarEmpleados() {
        try {
            Statement stmt = conexion.conn.createStatement();
            return stmt.executeQuery("SELECT * FROM empleados;");
        } catch (SQLException ex) {
            throw new RuntimeException("Error al listar empleados", ex);
        }
    }
}
