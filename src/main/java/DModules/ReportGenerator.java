package DModules;

import DBConexiones.ConexionDB;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class ReportGenerator {
    
    private static final Logger logger = Logger.getLogger(ReportGenerator.class.getName());

    public static void generarReporte(String nombreReporte, String fechaInicio, String fechaFin) {
        // Usamos el nuevo método getConexion() a través de una instancia de ConexionDB
        try (Connection con = new ConexionDB().getConexion()) {

            if (con == null) {
                JOptionPane.showMessageDialog(null, "Error: La conexión a la base de datos es nula.", "Error de Conexión", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Map<String, Object> parametros = new HashMap<>();
            parametros.put("FechaInicio", fechaInicio);
            parametros.put("FechaFin", fechaFin);

            String reportePath = "./Informes/" + nombreReporte + ".jasper";
            
            logger.log(Level.INFO, "Generando reporte: {0} con Fechas: {1} a {2}", new Object[]{nombreReporte, fechaInicio, fechaFin});

            JasperPrint reporteLleno = JasperFillManager.fillReport(
                reportePath,
                parametros, 
                con 
            );

            JasperViewer viewer = new JasperViewer(reporteLleno, false);
            viewer.setTitle("Informe - " + nombreReporte);
            viewer.setVisible(true);

        } catch (JRException e) {
            JOptionPane.showMessageDialog(null, "Error al llenar el informe. Verifique la ruta del .jasper y los parámetros.", "Error de JasperReports", JOptionPane.ERROR_MESSAGE);
            logger.log(Level.SEVERE, "Error de JasperReports", e);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error de base de datos: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
            logger.log(Level.SEVERE, "Error SQL en ReportGenerator", e);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            logger.log(Level.SEVERE, "Error inesperado en ReportGenerator", e);
        }
        // El try-with-resources cierra la conexión automáticamente
    }
}