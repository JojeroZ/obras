package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase que inserta una nueva obra en la tabla OBRAS.
 */
public class QryInsertarObras {

    private ConexionDB conexionDB;
    private Connection con;


    public boolean insertarObra(String codObra, String descripcion, String fechaTermina, int descuento) {
        boolean insertado = false;
        Statement stmt = null;

        try {
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            // Si la fecha está vacía o null, usar valor por defecto (21001231)
            if (fechaTermina == null || fechaTermina.trim().isEmpty()) {
                fechaTermina = "21001231";
            }

            String sql = "INSERT INTO OBRAS (COD_OBRA, DESCRIPCION, FEC_TERMINA, DESCUENTO) VALUES ("
                    + "'" + codObra + "', "
                    + "'" + descripcion + "', "
                    + "'" + fechaTermina + "', "
                    + "'" + descuento + "')";

            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                insertado = true;
                System.out.println("Obra con código " + codObra + " insertada correctamente.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryInsertarObras.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryInsertarObras.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return insertado;
    }
}
