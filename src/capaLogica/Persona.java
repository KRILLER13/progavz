/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

/**
 *
 * @author Manu
 */

public class Persona {

    public void setAnio(int anio) {
        this.anio = anio;
    }
    
   private String nombre;
   private String segundonombre;
   private String apellido;
   private String segundoapellido;
   private int dia;
   private int mes;
   private int anio;
   private int documento;
   private String correo;

    public Persona(String nombre, String segundonombre, String apellido, String segundoapellido, int dia, int mes, int anio, int documento, String correo) {
    setNombre(nombre);
    setSegundonombre(segundonombre);
    setApellido(apellido);
    setSegundoapellido(segundoapellido);
    setCorreo(correo);
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
        this.documento = documento;
    }
    
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre.toUpperCase();
    }
    
    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo.toLowerCase();
    }

    public String getSegundonombre() {
        return segundonombre;
    }

    public void setSegundonombre(String segundonombre) {
        this.segundonombre = segundonombre.toUpperCase();
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido.toUpperCase();
    }

    public String getSegundoapellido() {
        return segundoapellido;
    }

    public void setSegundoapellido(String segundoapellido) {
        this.segundoapellido = segundoapellido.toUpperCase();
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAño(int anio) {
        this.anio = anio;
    }

    public int getDocumento() {
        return documento;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }
    
    
}