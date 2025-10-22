/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.read;


import java.util.List;



/**
 *
 * @author ozoca
 */


public class Main {

    public static void main(String[] args) {
        Read lector = new Read();
        List<String> lineas = lector.enviarLinea();
        
        

        if (lineas != null) {
            bin procesador = new bin();
            for (String linea : lineas) {
                procesador.recibirLinea(linea);
            }
        }
        java.awt.EventQueue.invokeLater(() -> new interfaz().setVisible(true));
    }
    
    
}
