/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaPersistencia;

import capaExcepcion.Excepciones;
import capaLogica.Docente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Manu
 */
public class persistenciaDocente {

    public persistenciaDocente() {
    }
    
    

    private static final String SQLGuardar=("INSERT INTO gestor_ard.docentes(nombre,apellido,segundonombre,segundoapellido,dia,mes,anio,documento,correo,justificadas,injustificadas)VALUES (?,?,?,?,?,?,?,?,?,?,?)");
    private static final String SQLBuscar=("SELECT * FROM gestor_ard.docentes WHERE documento=?");
    private static final String SQLEliminar = ("DELETE FROM gestor_ard.docentes WHERE documento= ?");
    private static final String SQLEditar = ("UPDATE gestor_ard.docentes SET nombre=?, segundonombre=?, apellido=?, segundoapellido=?, dia=?, mes=?, anio=?, correo=?, justificadas=?, injustificadas=? WHERE documento=?");
    private static final String SQLRecibir = ("SELECT * FROM gestor_ard.docentes");
     
    public baseDeDatos cone=new baseDeDatos();
     public PreparedStatement ps;
     public ResultSet rs;
   
      public void  guardarDocente(Docente doc)throws Exception,SQLException {
       
        try { 
        int resultado = 0;




            Connection con = cone.getConnection();

            ps = (PreparedStatement) con.prepareStatement(SQLGuardar);
            ps.setString(1, doc.getNombre()); 
            ps.setString(2, doc.getApellido());  
            ps.setString(3, doc.getSegundonombre());
            ps.setString(4, doc.getSegundoapellido());
            ps.setInt(5, doc.getDia()); 
            ps.setInt(6, doc.getMes());  
            ps.setInt(7, doc.getAnio());
            ps.setInt(8, doc.getDocumento());
            ps.setString(9, doc.getCorreo());
            ps.setInt(10, doc.getIna_justificadas());
            ps.setInt(11, doc.getIna_injustificadas());
            
          

            resultado = ps.executeUpdate();


        } catch (SQLException e) {

            throw new Exception("Error al guardar al docente: " + e.getMessage());

        }
    }
      public Docente buscarDocente(int documento)throws Excepciones,SQLException{
       Docente doc = null;
          Connection con;
       try {
            con = cone.getConnection();
            ps = (PreparedStatement) con.prepareStatement(SQLBuscar);
            ps.setInt(1, documento);
            rs = ps.executeQuery();
            if (rs.next()) {
                
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                String segundonombre = rs.getString("segundonombre");
                String segundoapellido = rs.getString("segundoapellido");
                int dia = rs.getInt("dia");
                int mes = rs.getInt("mes");
                int anio = rs.getInt("anio");
                int cedula = rs.getInt("documento");
                int justificada = rs.getInt("justificadas");
                int injustificada = rs.getInt("justificadas");
                String correo = rs.getString("correo");

                doc = new Docente(nombre,segundonombre,apellido,segundoapellido,dia,mes,anio,cedula,correo,justificada,injustificada);  
            }
            con.close();
        } catch (Exception e) {
            
            throw new Excepciones("Error al buscar al docente: " + e.getMessage());
        }

        return doc;
       }
        public void eliminarDocente(int documento) throws Exception {

        try {
            String Eliminacion = null;
            Connection conexion;
            conexion = cone.getConnection();

            ps = conexion.prepareStatement(SQLEliminar);
            ps.setInt(1, documento);
            int resultado = ps.executeUpdate();

            conexion.close();
        } catch (Exception e) {
            System.out.println("Error al eliminar al docente: " + e);
        }

    }
        
        public void editarDocente(Docente doc) throws Exception {
    try (Connection conexion = cone.getConnection();
         PreparedStatement ps = conexion.prepareStatement(SQLEditar)) {

        ps.setString(1, doc.getNombre());
        ps.setString(2, doc.getSegundonombre());
        ps.setString(3, doc.getApellido());
        ps.setString(4, doc.getSegundoapellido());
        ps.setInt(5, doc.getDia());
        ps.setInt(6, doc.getMes());
        ps.setInt(7, doc.getAnio());
        ps.setString(8, doc.getCorreo());
        ps.setInt(9, doc.getIna_justificadas());   
        ps.setInt(10, doc.getIna_injustificadas()); 
        ps.setInt(11, doc.getDocumento());         

        int filas = ps.executeUpdate();
        if (filas == 0) {
            throw new Excepciones("No se encontró ningún docente con documento " + doc.getDocumento());
        }

    } catch (Exception e) {
        throw new Excepciones("Error al editar al docente: " + e.getMessage());
    }
}


        public ArrayList<Docente> recibirDocentes() throws Exception {
    ArrayList<Docente> listaDocentes = new ArrayList<>();

    try (Connection conexion = cone.getConnection();
         PreparedStatement ps = conexion.prepareStatement(SQLRecibir);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) { // Por cada fila
            Docente doc = new Docente(
                    rs.getString("nombre"),
                    rs.getString("segundonombre"),
                    rs.getString("apellido"),
                    rs.getString("segundoapellido"),
                    rs.getInt("dia"),
                    rs.getInt("mes"),
                    rs.getInt("anio"),
                    rs.getInt("documento"),
                    rs.getString("correo"),
                    rs.getInt("justificadas"),
                    rs.getInt("injustificadas")
            );
            listaDocentes.add(doc); 
        }

    } catch (Exception e) {
        throw new Exception("Error al recibir los docentes: " + e.getMessage());
    }

    return listaDocentes;
}

}
