/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

/**
 *
 * @author Manu
 */
public class Adscripto extends Persona{
   private String contraseña;

    public Adscripto(String nombre, String segundonombre, String apellido, String segundoapellido, int dia, int mes, int anio, int documento, String correo, String contraseña) {
        super(nombre, segundonombre, apellido, segundoapellido, dia, mes, anio, documento, correo);
        this.contraseña = contraseña;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
    
    public String toString() {
        String nombrecompleto = getNombre() + " " + getApellido();
        return nombrecompleto;
    }
   
}
