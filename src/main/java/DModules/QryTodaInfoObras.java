package DModules;

import DBConexiones.ConexionDB;
import DSources.DSObras;
import java.sql.*;
import java.util.*;
import java.util.logging.*;

public class QryTodaInfoObras {
    public ConexionDB ConexBDQT;
    public Connection conObras;

    public List<DSObras> QryCargaTodaInfoObras() throws SQLException {
        List<DSObras> todaInfoObras = new ArrayList<>();

        try {
            ConexBDQT = new ConexionDB();
            conObras = ConexBDQT.conex;
            if (conObras == null) {
                System.out.println("Error: conexión nula.");
                return todaInfoObras;
            }
            System.out.println("Conexión correcta a BD.");
        } catch (SQLException ex) {
            Logger.getLogger(QryTodaInfoTrabaja.class.getName()).log(Level.SEVERE, null, ex);
            return todaInfoObras;
        }

        String sql = "SELECT COD_OBRA, DESCRIPCION, FEC_TERMINA, DESCUENTO FROM OBRAS ";
        try (PreparedStatement st = conObras.prepareStatement(sql);
             ResultSet rs = st.executeQuery()) {
            
            while (rs.next()) {
                String Codigo = rs.getString("COD_OBRA");
                String Descripcion = rs.getString("DESCRIPCION");
                String Fecha = rs.getString("FEC_TERMINA");
                int Descuento = rs.getInt("DESCUENTO");

                todaInfoObras.add(new DSObras(Codigo, Descripcion, Fecha, Descuento));
                System.out.println("Cargado Obra: " + Codigo);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return todaInfoObras;
    }
}
