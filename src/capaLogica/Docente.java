/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

/**
 *
 * @author Manu
 */
public class Docente extends Persona {

    private int justificadas;
    private int injustificadas;

    public Docente(String nombre, String segundonombre, String apellido, String segundoapellido, int dia, int mes, int año, int documento, String correo, int justificadas, int injustificadas) {
        super(nombre, segundonombre, apellido, segundoapellido, dia, mes, año, documento, correo);
        this.justificadas = justificadas;
        this.injustificadas = injustificadas;
    }
    
     public Docente(String nombre, String segundonombre, String apellido, String segundoapellido, int dia, int mes, int año, int documento, String correo) {
        super(nombre, segundonombre, apellido, segundoapellido, dia, mes, año, documento, correo);
        this.justificadas = 0;
        this.injustificadas = 0;
    }

    public int getIna_justificadas() {
        return justificadas;
    }

    public void setIna_justificadas(int ina_justificadas) {
        this.justificadas = ina_justificadas;
    }

    public int getIna_injustificadas() {
        return injustificadas;
    }

    public void setIna_injustificadas(int ina_injustificadas) {
        this.injustificadas = ina_injustificadas;
    }

    @Override
    public String toString() {
        String nombrecompleto = getNombre() + " " + getApellido();
        return nombrecompleto;
    }

}
