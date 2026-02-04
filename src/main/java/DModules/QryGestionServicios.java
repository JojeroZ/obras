package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class QryGestionServicios {

    /**
     * Carga la tabla con nombres legibles para el usuario.
     * Incluimos NIF y Código de Obra al final para poder borrar con precisión.
     */
    public DefaultTableModel obtenerTablaServicios() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        modelo.addColumn("Trabajador"); // Col 0
        modelo.addColumn("Obra");       // Col 1
        modelo.addColumn("Fecha");      // Col 2
        modelo.addColumn("Entrada");    // Col 3
        modelo.addColumn("Salida");     // Col 4
        modelo.addColumn("NIF_HIDDEN"); // Col 5 (Para el DELETE)
        modelo.addColumn("COD_HIDDEN"); // Col 6 (Para el DELETE)

        String sql = "SELECT T.NOMBRE, O.DESCRIPCION, S.FECHA, S.HORA_ENT, S.HORA_SAL, S.NIF_TRAB, S.COD_OBRA " +
                     "FROM SERVICIOS S " +
                     "JOIN TRABAJADORES T ON S.NIF_TRAB = T.NIF " +
                     "JOIN OBRAS O ON S.COD_OBRA = O.COD_OBRA " +
                     "ORDER BY S.FECHA DESC, S.HORA_ENT DESC";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("NOMBRE"),
                    rs.getString("DESCRIPCION"),
                    rs.getString("FECHA"),
                    rs.getString("HORA_ENT"),
                    rs.getString("HORA_SAL"),
                    rs.getString("NIF_TRAB"),
                    rs.getString("COD_OBRA")
                });
            }
        }
        return modelo;
    }

    /**
     * Verifica que el trabajador no tenga otro servicio
     * que se cruce en el mismo horario y fecha.
     */
    public boolean verificarSolapamiento(String nif, String fecha, String hEnt, String hSal) throws SQLException {
        // Un servicio se solapa si empieza antes de que el otro termine 
        // Y termina después de que el otro empiece.
        String sql = "SELECT COUNT(*) FROM SERVICIOS " +
                     "WHERE NIF_TRAB = ? AND FECHA = ? " +
                     "AND HORA_ENT < ? AND HORA_SAL > ?";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nif);
            ps.setString(2, fecha);
            ps.setString(3, hSal); // El nuevo servicio empieza antes de que el existente termine
            ps.setString(4, hEnt); // El nuevo servicio termina después de que el existente empiece

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    /**
     * Inserta un nuevo servicio en la base de datos.
     */
    public boolean insertarServicio(String nif, String codObra, String fecha, String hEnt, String hSal) throws SQLException {
        String sql = "INSERT INTO SERVICIOS (NIF_TRAB, COD_OBRA, FECHA, HORA_ENT, HORA_SAL) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nif);
            ps.setString(2, codObra);
            ps.setString(3, fecha);
            ps.setString(4, hEnt);
            ps.setString(5, hSal);

            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Elimina un servicio usando su Clave Primaria completa.
     */
    public boolean eliminarServicio(String nif, String codObra, String fecha, String hEnt) throws SQLException {
        String sql = "DELETE FROM SERVICIOS WHERE NIF_TRAB = ? AND COD_OBRA = ? AND FECHA = ? AND HORA_ENT = ?";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nif);
            ps.setString(2, codObra);
            ps.setString(3, fecha);
            ps.setString(4, hEnt);

            return ps.executeUpdate() > 0;
        }
    }
}