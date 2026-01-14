package DModules;

import DBConexiones.ConexionDB;
import DSources.DSTrabajadores;
import java.sql.*;
import java.util.*;
import java.util.logging.*;

public class QryTodaInfoTrabaja {
    public ConexionDB ConexBDQT;
    public Connection conTrabajadores;

    public List<DSTrabajadores> QryCargaTodaInfoTrabajadores() throws SQLException {
        List<DSTrabajadores> todaInfoTrabajadores = new ArrayList<>();

        try {
            ConexBDQT = new ConexionDB();
            conTrabajadores = ConexBDQT.conex;
            if (conTrabajadores == null) {
                System.out.println("Error: conexión nula.");
                return todaInfoTrabajadores;
            }
            System.out.println("Conexión correcta a BD.");
        } catch (SQLException ex) {
            Logger.getLogger(QryTodaInfoTrabaja.class.getName()).log(Level.SEVERE, null, ex);
            return todaInfoTrabajadores;
        }

        String sql = "SELECT NIF, NOMBRE, POBLACION, PVP_HORA, TIPO FROM TRABAJADORES ORDER BY NOMBRE ASC";
        try (PreparedStatement st = conTrabajadores.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
                String nif = rs.getString("NIF");
                String nombre = rs.getString("NOMBRE");
                String poblacion = rs.getString("POBLACION");
                int pvpHora = rs.getInt("PVP_HORA");
                int tipo = rs.getInt("TIPO");

                todaInfoTrabajadores.add(new DSTrabajadores(nif, "", nombre, poblacion, pvpHora, tipo));
                System.out.println("✔ Cargado trabajador: " + nombre);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return todaInfoTrabajadores;
    }
}
