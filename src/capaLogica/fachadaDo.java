/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

import capaExcepcion.Excepciones;
import capaPersistencia.persistenciaDocente;
import java.util.ArrayList;

/**
 *
 * @author Manu
 */
public class fachadaDo {
    private static persistenciaDocente doc = new persistenciaDocente();

    public void guardarDocente(Docente docs) throws Excepciones, Exception {
            doc.guardarDocente(docs);
    }
    
    public Docente buscarDocente(int documento) throws Excepciones, Exception {
           return doc.buscarDocente(documento);
    }
    
    public void eliminarDocente(int documento) throws Excepciones, Exception {
            doc.eliminarDocente(documento);
    }
    
public void editarDocente(Docente docs) throws Excepciones, Exception {
            doc.editarDocente(docs);
    }
public ArrayList<Docente> recibirDocentes() throws Excepciones, Exception {
            return doc.recibirDocentes();
    }
}
