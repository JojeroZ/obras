/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DModules;

import DBConexiones.ConexionDB; 
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author jerol
 */
public class QryInsertarServicio {
    private ConexionDB conexionDB;
    private Connection con;

public boolean insertarServicio(String nif, String codigoObra, String fechaSql, String horaEntrada, String horaSalida) {
        
        boolean insertado = false;
        Statement stmt = null;

        try {
            conexionDB = new ConexionDB();
            con = conexionDB.conex; 
            stmt = con.createStatement();

            String sql = "INSERT INTO SERVICIOS (NIF_TRAB, COD_OBRA, FECHA, HORA_ENT, HORA_SAL) VALUES ("
                    + "'" + nif + "', "
                    + "'" + codigoObra + "', "
                    + "'" + fechaSql + "', "      // Debe ser CHAR(8) -> 'YYYYMMDD'
                    + "'" + horaEntrada + "', "   // Debe ser CHAR(4) -> 'HHMM'
                    + "'" + horaSalida + "')";

            System.out.println("Ejecutando SQL: " + sql);

            int filas = stmt.executeUpdate(sql);
            if (filas > 0) {
                insertado = true;
                System.out.println("Servicio para NIF " + nif + " insertado correctamente.");
            }

        } catch (SQLException ex) {
            Logger.getLogger(QryInsertarServicio.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException ex) {
                Logger.getLogger(QryInsertarServicio.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        return insertado;
    }
}

