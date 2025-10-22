/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.read;

import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 *
 * @author ozoca
 */
public class Read {
    
    public List<String> enviarLinea() {
        try {
            Path filename = Paths.get("C:\\Users\\ozoca\\Documents\\programacion_av\\tarea-clase-21-10\\datos.csv");
            Charset charset = Charset.forName("utf-8");
            List<String> contents = Files.readAllLines(filename, charset);
            return contents;
        } catch (java.io.IOException e) {
            e.printStackTrace();
            return null;
        }
        
    }
}
