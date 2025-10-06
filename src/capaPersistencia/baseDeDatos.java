/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaPersistencia;

import capaExcepcion.Excepciones;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Manu
 */
public class baseDeDatos {
    
    public static Connection getConnection() throws Excepciones {
     Connection con=null;
    try{
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestor_ard?zeroDateTimeBehavior=CONVERT_TO_NULL","root","");
    }catch (SQLException sqle){
        throw new Excepciones("Error SQL: " + sqle.getMessage());
    }
    return con;   
    }
    
}


