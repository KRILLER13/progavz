/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

import capaExcepcion.Excepciones;
import capaPersistencia.persistenciaInasistencia;
import java.util.ArrayList;

/**
 *
 * @author Manu
 */
public class fachadaIna {
       private static persistenciaInasistencia in = new persistenciaInasistencia();

    public void guardarInasistencia(Inasistencia ina) throws Excepciones, Exception {
            in.guardarInasistencia(ina);
    }
    
    public Inasistencia buscarInasistencia(int documento, int dia, int mes) throws Excepciones, Exception {
           return in.buscarInasistencia(documento, dia, mes);
    }
    
    public void eliminarInasistencia(int documento, int dia, int mes) throws Excepciones, Exception {
            in.eliminarInasistencia(documento, dia, mes);
    }
    
    public void eliminarInasistencias(int documento) throws Excepciones, Exception {
            in.eliminarInasistencias(documento);
    }
    
public void editarInasistencia(Inasistencia nueva, Inasistencia vieja) throws Excepciones, Exception {
            in.editarInasistencia(nueva, vieja);
    }
public ArrayList<Inasistencia> recibirInasistencias() throws Excepciones, Exception {
            return in.recibirInasistencias();
    }
}
