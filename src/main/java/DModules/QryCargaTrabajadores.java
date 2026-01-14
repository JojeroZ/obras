/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DModules;

import DBConexiones.ConexionDB;
import DSources.DSTrabajadores;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author eromero
 */
public class QryCargaTrabajadores {
    //Conexion a DataBase
    public ConexionDB ConexBDQT;
    public Connection conTrabajadores;
    public boolean Insertado;
    
    public List<DSTrabajadores> QryCargaTrabajadores() throws SQLException{
      List<DSTrabajadores> ArrayTrabajadores = new ArrayList<>();
    try {
        ConexBDQT = new ConexionDB();
        conTrabajadores = ConexBDQT.conex;
        System.out.println("Conexión a base de datos correcta para Trabajadores");
    } catch (SQLException ex) {
        Logger.getLogger(QryCargaTrabajadores.class.getName()).log(Level.SEVERE, null, ex);
    } 

    // Se añade POBLACION y PVP_HORA a la consulta
    String sql = "SELECT NIF, NOMBRE || ' ' || substr(NIF,7) AS DESCRIPCION, POBLACION, PVP_HORA, TIPO "
            + "FROM TRABAJADORES ORDER BY NOMBRE ASC";   
    PreparedStatement statement;
    System.out.println("Declaracion statement");    
    statement = conTrabajadores.prepareStatement(sql);
    System.out.println("Preparado el Statement");        
    ResultSet resultSet = statement.executeQuery();
    System.out.println("Ejecutada la Query de TRABAJADORES");

    while (resultSet.next()) {
        String Nif = resultSet.getString("NIF");
        String Descripcion = resultSet.getString("DESCRIPCION");
        String Poblacion = resultSet.getString("POBLACION");
        int PvpHora = resultSet.getInt("PVP_HORA");
        int Tipo = resultSet.getInt("TIPO");

        ArrayTrabajadores.add(new DSTrabajadores(Nif, Descripcion,"", Poblacion, PvpHora, Tipo));
        System.out.println("Valores: NIF=" + Nif + " DESCRIPCION=" + Descripcion + 
                           " POBLACION=" + Poblacion + " PVP_HORA=" + PvpHora + " TIPO=" + Tipo);
    }

    conTrabajadores.close();
    System.out.println("CIERRE DE LA CONEXION de Trabajadores realizada con exito");

    return ArrayTrabajadores;
}    
}
