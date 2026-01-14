package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase para modificar un trabajador pasando los datos como parámetros individuales.
 */
public class QryModificaTrabajador {
    
    private ConexionDB conexionDB;
    private Connection con;


    public boolean modificarTrabajador(String nif, String nombre, String poblacion, int pvpHora, int tipo) {
        boolean actualizado = false;
        Statement stmt = null;
        
        try {
             conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();
            
            String sql = "UPDATE TRABAJADORES SET "
                    + "NOMBRE = '" + nombre + "', "
                    + "POBLACION = '" + poblacion + "', "
                    + "PVP_HORA = " + pvpHora + ", "
                    + "TIPO = " + tipo + " "
                    + "WHERE NIF = '" + nif + "'";
            
            System.out.println("Ejecutando SQL: " + sql);
            
            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                actualizado = true;
                System.out.println("Trabajador con NIF " + nif + " actualizado correctamente.");
            } else {
                System.out.println("No se encontró ningún trabajador con NIF " + nif);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(QryModificaTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryModificaTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        return actualizado;
    }
}
