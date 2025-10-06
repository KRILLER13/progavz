/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaPersistencia;

import capaExcepcion.Excepciones;
import capaLogica.Adscripto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Manu
 */
public class persistenciaAdscripto {

    private static final String SQLGuardar=("INSERT INTO gestor_ard.adscriptos(nombre,apellido,segundonombre,segundoapellido,dia,mes,anio,documento,correo,contraseña)VALUES (?,?,?,?,?,?,?,?,?,?)");
    private static final String SQLBuscar=("SELECT * FROM gestor_ard.adscriptos where documento=?");
    private static final String SQLEliminar = ("DELETE FROM gestor_ard.adscriptos WHERE documento= ?");
    private static final String SQLEditar = ("UPDATE gestor_ard.adscriptos SET nombre=?, segundonombre=?, apellido=?, segundoapellido=?, dia=?, mes=?, anio=?, correo=?, contraseña=? WHERE documento=?");
    private static final String SQLRecibir = ("SELECT * FROM gestor_ard.adscriptos");
     
    public baseDeDatos cone=new baseDeDatos();
     public PreparedStatement ps;
     public ResultSet rs;

    public persistenciaAdscripto() {
    }
   
      public void  guardarAdscripto(Adscripto ad)throws Exception,SQLException {
       
        try { 
        int resultado = 0;




            Connection con = cone.getConnection();

            ps = (PreparedStatement) con.prepareStatement(SQLGuardar);
            ps.setString(1, ad.getNombre()); 
            ps.setString(2, ad.getApellido());  
            ps.setString(3, ad.getSegundonombre());
            ps.setString(4, ad.getSegundoapellido());
            ps.setInt(5, ad.getDia()); 
            ps.setInt(6, ad.getMes());  
            ps.setInt(7, ad.getAnio());
            ps.setInt(8, ad.getDocumento());
            ps.setString(9, ad.getCorreo());
            ps.setString(10, ad.getContraseña());
          

            resultado = ps.executeUpdate();


        } catch (SQLException e) {

            throw new Exception("Error al guardar al adscripto: " + e.getMessage());

        }
    }
      public Adscripto buscarAdscripto(int documento)throws Excepciones,SQLException{
       Adscripto ad;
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
                String contraseña = rs.getString("contraseña");
                String correo = rs.getString("correo");

                ad = new Adscripto(nombre,segundonombre,apellido,segundoapellido,dia,mes,anio,cedula,correo,contraseña);  
            } else {
                throw new Excepciones("El adscripto no esta registrado");
            }

            con.close();
        } catch (Exception e) {
            
            throw new Excepciones("Error al buscar adscripto: " + e.getMessage());
        }

        return ad;
       } 
        public void eliminarAdscripto(int documento) throws Exception {

        try {
            String Eliminacion = null;
            Connection conexion;
            conexion = cone.getConnection();

            ps = conexion.prepareStatement(SQLEliminar);
            ps.setInt(1, documento);
            int resultado = ps.executeUpdate();

            if (rs.next()) {
                Eliminacion = "Adscripto Eliminado";

            } else {
                Eliminacion = "El Adscripto  que desea eliminar no se encuentra";
            }
            conexion.close();
        } catch (Exception e) {
            System.out.println("Error al eliminar al adscripto: " + e);
        }

    }
        
        public void editarAdscripto(Adscripto ad) throws Exception {
    try (Connection conexion = cone.getConnection();
         PreparedStatement ps = conexion.prepareStatement(SQLEditar)) {

        ps.setString(1, ad.getNombre());
        ps.setString(2, ad.getSegundonombre());
        ps.setString(3, ad.getApellido());
        ps.setString(4, ad.getSegundoapellido());
        ps.setInt(5, ad.getDia());
        ps.setInt(6, ad.getMes());
        ps.setInt(7, ad.getAnio());
        ps.setString(8, ad.getCorreo());
        ps.setString(9, ad.getContraseña());
        ps.setInt(10, ad.getDocumento()); 


    } catch (Exception e) {
        throw new Exception("Error al editar al adscripto: " + e.getMessage());
    }
        }

        public ArrayList<Adscripto> recibirAdscriptos() throws Exception {
    ArrayList<Adscripto> listaAdscriptos = new ArrayList<>();

    try (Connection conexion = cone.getConnection();
         PreparedStatement ps = conexion.prepareStatement(SQLRecibir);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) { // Por cada fila
            Adscripto ad = new Adscripto(
                    rs.getString("nombre"),
                    rs.getString("segundonombre"),
                    rs.getString("apellido"),
                    rs.getString("segundoapellido"),
                    rs.getInt("dia"),
                    rs.getInt("mes"),
                    rs.getInt("anio"),
                    rs.getInt("documento"),
                    rs.getString("correo"),
                    rs.getString("contraseña")
            );
            listaAdscriptos.add(ad); 
        }

    } catch (Exception e) {
        throw new Exception("Error al recibir los adscriptos: " + e.getMessage());
    }

    return listaAdscriptos;
}

}
