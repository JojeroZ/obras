package DModules;

import DBConexiones.ConexionDB;
import DSources.DSTrabajadores;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class QryGestionTrabajadores {

    // 1. MÉTODO PARA EL LOGIN Y COMBOBOX (Con Censura SQL)
    public List<DSTrabajadores> QryCargaTodaInfoTrabajadores() throws SQLException {
        List<DSTrabajadores> lista = new ArrayList<>();
        
        // TU QUERY ORIGINAL MEJORADA:
        // Seleccionamos NIF, NOMBRE (real), y la DESCRIPCION calculada
        String sql = "SELECT NIF, NOMBRE, (NOMBRE || ' ' || substr(NIF,7)) AS DESCRIPCION, POBLACION, PVP_HORA, TIPO "
                   + "FROM TRABAJADORES ORDER BY NOMBRE ASC";
        
        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                DSTrabajadores t = new DSTrabajadores();
                t.setNif(rs.getString("NIF"));
                t.setNombre(rs.getString("NOMBRE")); // Nombre limpio
                t.setDescripcion(rs.getString("DESCRIPCION")); // Nombre + NIF censurado
                t.setPoblacion(rs.getString("POBLACION"));
                t.setPVP_Hora(rs.getInt("PVP_HORA"));
                t.setTipo(rs.getInt("TIPO"));
                
                lista.add(t);
            }
        }
        return lista;
    }

    // 2. MÉTODO PARA LA TABLA (Muestra la Descripción Censurada)
    public DefaultTableModel obtenerTablaTrabajadores() throws SQLException {
        DefaultTableModel modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        modelo.addColumn("Trabajador (ID)"); // Col 0: Descripción Censurada
        modelo.addColumn("Población");       // Col 1
        modelo.addColumn("PVP Hora");        // Col 2
        modelo.addColumn("Tipo");            // Col 3
        modelo.addColumn("NIF_REAL");        // Col 4 (OCULTA)
        modelo.addColumn("NOMBRE_REAL");     // Col 5 (OCULTA)

        // Usamos la misma lógica SQL para que coincida
        String sql = "SELECT NIF, NOMBRE, (NOMBRE || ' ' || substr(NIF,7)) AS DESCRIPCION, POBLACION, PVP_HORA, TIPO FROM TRABAJADORES";

        try (Connection con = new ConexionDB().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tipoStr = (rs.getInt("TIPO") == 1) ? "Administrativo" : "Servicios";
                
                modelo.addRow(new Object[]{
                    rs.getString("DESCRIPCION"), // Lo que ve el usuario (Censurado)
                    rs.getString("POBLACION"),
                    rs.getInt("PVP_HORA"),
                    tipoStr,
                    rs.getString("NIF"),         // Datos reales ocultos para lógica
                    rs.getString("NOMBRE")
                });
            }
        }
        return modelo;
    }

    // ... (Mantén aquí los métodos insertarTrabajador, modificarTrabajador y eliminarTrabajador igual que antes)
    public boolean insertarTrabajador(String nif, String nombre, String pob, int pvp, int tipo) throws SQLException {
        String sql = "INSERT INTO TRABAJADORES (NIF, NOMBRE, POBLACION, PVP_HORA, TIPO) VALUES (?,?,?,?,?)";
        try (Connection con = new ConexionDB().getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nif); ps.setString(2, nombre); ps.setString(3, pob); ps.setInt(4, pvp); ps.setInt(5, tipo);
            return ps.executeUpdate() > 0;
        }
    }
    
    public boolean modificarTrabajador(String nif, String nombre, String pob, int pvp, int tipo) throws SQLException {
        String sql = "UPDATE TRABAJADORES SET NOMBRE=?, POBLACION=?, PVP_HORA=?, TIPO=? WHERE NIF=?";
        try (Connection con = new ConexionDB().getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre); ps.setString(2, pob); ps.setInt(3, pvp); ps.setInt(4, tipo); ps.setString(5, nif);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminarTrabajador(String nif) throws SQLException {
        String sql = "DELETE FROM TRABAJADORES WHERE NIF=?";
        try (Connection con = new ConexionDB().getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nif); return ps.executeUpdate() > 0;
        }
    }
}