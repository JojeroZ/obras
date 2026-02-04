package DBConexiones;

import java.sql.Connection;
import static java.sql.DriverManager.getConnection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionDB {
    private String strDriver = "jdbc:sqlite:./BDatos/EjercicioClaseSepEvalIni.db";
    private Connection conex = null;

    public ConexionDB() throws SQLException {
        try {
            conex = getConnection(this.strDriver, "", "");
            System.out.println("Éxito al conectar: " + strDriver);
        } catch (SQLException ex) {
            System.out.println("ERROR CONEXIÓN DB: " + ex);
            Logger.getLogger(ConexionDB.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Connection getConexion() {
        return conex;
    }
}