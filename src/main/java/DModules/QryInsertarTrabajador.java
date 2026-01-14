package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Clase que inserta un nuevo trabajador en la tabla TRABAJADORES.
 */
public class QryInsertarTrabajador {

    private ConexionDB conexionDB;
    private Connection con;

    
    public boolean insertarTrabajador(String nif, String nombre, String poblacion, int pvpHora, String tipo) {
        boolean insertado = false;
        Statement stmt = null;

        try {
            int t= 0;
            if(tipo.equals("Administrativo")){
                t=1;
            }
            conexionDB = new ConexionDB();
            con = conexionDB.conex;
            stmt = con.createStatement();

            String sql = "INSERT INTO TRABAJADORES (NIF, NOMBRE, POBLACION, PVP_HORA, TIPO) VALUES ("
                    + "'" + nif + "', "
                    + "'" + nombre + "', "
                    + "'" + poblacion + "', "
                    + pvpHora + ", "
                    + t + ")";

            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                insertado = true;
                System.out.println("Trabajador con NIF " + nif + " insertado correctamente.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryInsertarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryInsertarTrabajador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return insertado;
    }
}

