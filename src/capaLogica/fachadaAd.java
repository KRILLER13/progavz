/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

import capaExcepcion.Excepciones;
import capaPersistencia.persistenciaAdscripto;
import java.util.ArrayList;

/**
 *
 * @author Manu
 */
public class fachadaAd {
       private static persistenciaAdscripto ad = new persistenciaAdscripto();

    public void guardarAdscripto(Adscripto ads) throws Excepciones, Exception {
            ad.guardarAdscripto(ads);
    }
    
    public Adscripto buscarAdscripto(int documento) throws Excepciones, Exception {
           return ad.buscarAdscripto(documento);
    }
    
    public void eliminarAdscripto(int documento) throws Excepciones, Exception {
            ad.eliminarAdscripto(documento);
    }
    
public void editarAdscripto(Adscripto ads) throws Excepciones, Exception {
            ad.editarAdscripto(ads);
    }
public ArrayList<Adscripto> recibirAdscriptos() throws Excepciones, Exception {
            return ad.recibirAdscriptos();
    }
}
