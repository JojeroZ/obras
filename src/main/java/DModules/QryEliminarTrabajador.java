
/**
 * Clase que inserta un nuevo trabajador en la tabla TRABAJADORES.
 */
package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase que elimina un trabajador de la tabla TRABAJADORES por su NIF.
 */
public class QryEliminarTrabajador {

    private ConexionDB conexionDB;
    private Connection con;

    public boolean eliminarTrabajador(String nif) {
        boolean eliminado = false;
        Statement stmt = null;

        try {
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            String sql = "DELETE FROM TRABAJADORES WHERE NIF = '" + nif + "'";
            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                eliminado = true;
                System.out.println("Trabajador con NIF " + nif + " eliminado correctamente.");
            } else {
                System.out.println("No se encontró ningún trabajador con NIF " + nif);
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryEliminarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryEliminarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return eliminado;
    }
}
