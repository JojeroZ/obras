/**
 * Clase que elimina una obra de la tabla OBRAS por su código.
 */
package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QryEliminarObra {

    private ConexionDB conexionDB;
    private Connection con;

    public boolean eliminarObra(String codObra) {
        boolean eliminado = false;
        Statement stmt = null;

        try {
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            String sql = "DELETE FROM OBRAS WHERE COD_OBRA = '" + codObra + "'";
            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                eliminado = true;
                System.out.println("Obra con código " + codObra + " eliminada correctamente.");
            } else {
                System.out.println("No se encontró ninguna obra con código " + codObra);
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryEliminarObra.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryEliminarObra.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return eliminado;
    }
}
