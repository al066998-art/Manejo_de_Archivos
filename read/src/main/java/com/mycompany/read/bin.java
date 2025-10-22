/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.read;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public class bin {

    public void recibirLinea(String linea) {
        try {
            String[] partes = linea.split(",");

            String nombre = partes[0];
            int edad = Integer.parseInt(partes[1]);
            double salario = Double.parseDouble(partes[2]);

            byte[] nombreBytes = nombre.getBytes(StandardCharsets.UTF_16BE);
            int charSize = nombreBytes.length;
            int intSize = 4*2;
            int doubleSize = 8;

            ByteBuffer buffer = ByteBuffer.allocate(charSize + intSize + doubleSize);
            buffer.put(nombreBytes);
            buffer.putInt(edad);
            buffer.putDouble(salario);

            File archivo = new File("C:\\Users\\ozoca\\Documents\\programacion_av\\tarea-clase-21-10\\datos.bin");


            try (FileOutputStream fos = new FileOutputStream(archivo, true)) {
                fos.write(buffer.array());
            }


        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
}


