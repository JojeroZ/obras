package DModules;

import DBConexiones.ConexionDB;
import DSources.DSObras;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class QryGestionObras {

    public List<DSObras> QryCargaTodaInfoObras() throws SQLException {
        List<DSObras> todaInfoObras = new ArrayList<>();
        String sql = "SELECT COD_OBRA, DESCRIPCION, FEC_TERMINA, DESCUENTO FROM OBRAS";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                todaInfoObras.add(new DSObras(
                    rs.getString("COD_OBRA"),
                    rs.getString("DESCRIPCION"),
                    rs.getString("FEC_TERMINA"),
                    rs.getInt("DESCUENTO")
                ));
            }
        }
        return todaInfoObras;
    }

    public DefaultTableModel obtenerTablaObras() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        modelo.addColumn("Código");       // Col 0
        modelo.addColumn("Descripción");  // Col 1
        modelo.addColumn("Fecha Fin");    // Col 2
        modelo.addColumn("Descuento");    // Col 3

        String sql = "SELECT COD_OBRA, DESCRIPCION, FEC_TERMINA, DESCUENTO FROM OBRAS";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("COD_OBRA"),
                    rs.getString("DESCRIPCION"),
                    rs.getString("FEC_TERMINA"),
                    rs.getInt("DESCUENTO") + "%"
                });
            }
        }
        return modelo;
    }

    public boolean insertarObra(String cod, String desc, String fecha, int descue) throws SQLException {
        String f = (fecha == null || fecha.trim().isEmpty()) ? "21001231" : fecha;
        String sql = "INSERT INTO OBRAS (COD_OBRA, DESCRIPCION, FEC_TERMINA, DESCUENTO) VALUES (?, ?, ?, ?)";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cod);
            ps.setString(2, desc);
            ps.setString(3, f);
            ps.setInt(4, descue);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean modificarObra(String cod, String desc, String fecha, int descue) throws SQLException {
        String f = (fecha == null || fecha.trim().isEmpty()) ? "21001231" : fecha;
        String sql = "UPDATE OBRAS SET DESCRIPCION = ?, FEC_TERMINA = ?, DESCUENTO = ? WHERE COD_OBRA = ?";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, desc);
            ps.setString(2, f);
            ps.setInt(3, descue);
            ps.setString(4, cod); // Usamos el código de la caja de texto (bloqueada)
            return ps.executeUpdate() > 0;
        }
    }

    // 5. ELIMINAR
    public boolean eliminarObra(String cod) throws SQLException {
        String sql = "DELETE FROM OBRAS WHERE COD_OBRA = ?";
        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cod);
            return ps.executeUpdate() > 0;
        }
    }
}