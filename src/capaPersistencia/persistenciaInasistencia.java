/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaPersistencia;

import capaExcepcion.Excepciones;
import capaLogica.Inasistencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Manu
 */
public class persistenciaInasistencia {

    public persistenciaInasistencia() {
    }
    
    

    private static final String SQLGuardar = ("INSERT INTO gestor_ard.inasistencias(id_docente,id_adscripto,diainicio,mesinicio,horainicio,minutoinicio,diafin,mesfin,horafin,minutofin,justificada,motivo)VALUES (?,?,?,?,?,?,?,?,?,?,?,?)");
    private static final String SQLBuscar = ("SELECT * FROM gestor_ard.inasistencias WHERE id_docente=? AND mesinicio=? AND diainicio=?");
    private static final String SQLEliminar = ("DELETE FROM gestor_ard.inasistencias WHERE id_docente=? AND mesinicio=? AND diainicio=?");
    private static final String SQLEliminarTodos = ("DELETE FROM gestor_ard.inasistencias WHERE id_docente=?");

    private static final String SQLEditar = ("UPDATE gestor_ard.inasistencias SET id_adscripto=?,diainicio=?,mesinicio=?,horainicio=?,minutoinicio=?,diafin=?,mesfin=?,horafin=?,minutofin=?,justificada=?,motivo=? WHERE id_docente=? AND diainicio=? AND mesinicio=?");
    private static final String SQLRecibir = ("SELECT * FROM gestor_ard.inasistencias");
     
    public baseDeDatos cone=new baseDeDatos();
     public PreparedStatement ps;
     public ResultSet rs;
   
      public void  guardarInasistencia(Inasistencia ina)throws Exception,SQLException {
       
        try { 
        int resultado = 0;

            Connection con = cone.getConnection();

            ps = (PreparedStatement) con.prepareStatement(SQLGuardar);
            ps.setInt(1, ina.getDocente()); 
            ps.setInt(2, ina.getAdscripto());  
            ps.setInt(3, ina.getDiainicio());
            ps.setInt(4, ina.getMesinicio());
            ps.setInt(5, ina.getHorainicio()); 
            ps.setInt(6, ina.getMinutoinicio());  
             ps.setInt(7, ina.getDiafin());
            ps.setInt(8, ina.getMesfin());
            ps.setInt(9, ina.getHorafin()); 
            ps.setInt(10, ina.getMinutofin()); 
            ps.setInt(11, ina.getJustificada());
            ps.setString(12, ina.getMotivo());
            
          

            resultado = ps.executeUpdate();


        } catch (SQLException e) {

            throw new Exception("Error al guardar la inasistencia: " + e.getMessage());

        }
    }
      public Inasistencia buscarInasistencia(int documento, int dia, int mes)throws Excepciones,SQLException{
       Inasistencia ina = null;
          Connection con;
       try {
            con = cone.getConnection();
            ps = (PreparedStatement) con.prepareStatement(SQLBuscar);
            ps.setInt(1, documento);
            ps.setInt(2, mes);
            ps.setInt(3, dia);
            rs = ps.executeQuery();
            if (rs.next()) {
                
                int docente = rs.getInt("id_docente");
                int creador = rs.getInt("id_adscripto");
                int diainicio= rs.getInt("diainicio");
                int mesinicio = rs.getInt("mesinicio");
                int horainicio = rs.getInt("horainicio");
                int minutoinicio = rs.getInt("minutoinicio");
                int diafin = rs.getInt("diafin");
                int mesfin = rs.getInt("mesfin");
                int horafin = rs.getInt("horafin");
                int minutofin = rs.getInt("minutofin");
                int justificada = rs.getInt("justificada");
                String motivo = rs.getString("motivo");

                ina = new Inasistencia(docente,creador,diainicio,mesinicio,horainicio,minutoinicio,diafin,mesfin,horafin,minutofin,justificada, motivo);  
            } 

            con.close();
        } catch (Excepciones | SQLException e) {
            
            throw new Excepciones("Error al buscar la inasistencia: " + e.getMessage());
        }

        return ina;
       }
        public void eliminarInasistencia(int documento, int dia, int mes) throws Exception {

        try {
            Connection conexion;
            conexion = cone.getConnection();

            ps = conexion.prepareStatement(SQLEliminar);
            ps.setInt(1, documento);
            ps.setInt(2, mes);
            ps.setInt(3, dia);
            int resultado = ps.executeUpdate();

            conexion.close();
        } catch (Excepciones | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar la inasistencia: " + e);
        }

    }
        
        public void eliminarInasistencias(int documento) throws Exception {

        try {
            Connection conexion;
            conexion = cone.getConnection();

            ps = conexion.prepareStatement(SQLEliminarTodos);
            ps.setInt(1, documento);

            int resultado = ps.executeUpdate();

            conexion.close();
        } catch (Excepciones | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar las inasistencias: " + e);
        }

    }
        
        
        public void editarInasistencia(Inasistencia nueva, Inasistencia vieja) throws Exception {
    try (Connection conexion = cone.getConnection();
         PreparedStatement ps = conexion.prepareStatement(SQLEditar)) {

        ps.setInt(1, nueva.getAdscripto());
        ps.setInt(2, nueva.getDiainicio());
        ps.setInt(3, nueva.getMesinicio());
        ps.setInt(4, nueva.getHorainicio());
        ps.setInt(5, nueva.getMinutoinicio());
        ps.setInt(6, nueva.getDiafin());
        ps.setInt(7, nueva.getMesfin());
        ps.setInt(8, nueva.getHorafin());   
        ps.setInt(9, nueva.getMinutofin()); 
        ps.setInt(10, nueva.getJustificada());
        ps.setString(11, nueva.getMotivo());
        ps.setInt(12, vieja.getDocente());
        ps.setInt(13, vieja.getDiainicio());
        ps.setInt(14, vieja.getMesinicio());
        

        int filas = ps.executeUpdate();
        if (filas == 0) {
            throw new Exception("No se encontró ninguna inasistencia con esa información");
        }

    } catch (Exception e) {
        throw new Exception("Error al editar la inasistencia: " + e.getMessage());
    }
}


        public ArrayList<Inasistencia> recibirInasistencias() throws Exception {
    ArrayList<Inasistencia> listaInasistencias = new ArrayList<>();

    try (Connection conexion = cone.getConnection();
         PreparedStatement ps = conexion.prepareStatement(SQLRecibir);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) { // Por cada fila
            Inasistencia ina = new Inasistencia(
                    rs.getInt("id_docente"),
                    rs.getInt("id_adscripto"),
                    rs.getInt("diainicio"),
                    rs.getInt("mesinicio"),
                    rs.getInt("horainicio"),
                    rs.getInt("minutoinicio"),
                    rs.getInt("diafin"),
                    rs.getInt("mesfin"),
                    rs.getInt("horafin"),
                    rs.getInt("minutofin"),
                    rs.getInt("justificada"),
                    rs.getString("motivo"))
            ;
            listaInasistencias.add(ina); 
        }

    } catch (Exception e) {
        throw new Exception("Error al recibir las inasistencias: " + e.getMessage());
    }

    return listaInasistencias;
}

}
