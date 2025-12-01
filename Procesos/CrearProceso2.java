/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.io.IOException;
import java.util.Scanner;

public class CrearProceso2 {
    public static void main(String[] args) {
        
        // programa pa ejecuta
        String RUTA_PROCESO =  "C:\\Windows\\notepad.exe";
       
        // PA crea el proceso
        ProcessBuilder pb = new ProcessBuilder(RUTA_PROCESO);
        
        // pa las opciones del teclao
        Scanner teclado = new Scanner(System.in);
       
        try {
            
            Process process = pb.start();
            
            System.out.println("¿Desea terminar el proceso? (S para finalizar, N para cancelar)");
            
            String opcion = teclado.nextLine();
            
            if (opcion.equalsIgnoreCase("S")){
                
            // si elije S:    
           
                process.destroy();
                
                Runtime.getRuntime().exec("taskkill /F /IM notepad.exe");
                
                System.out.println("El programa ha terminado.");
                
                
            }else{
                System.out.println("El proceso seguirá ejecutándose.");
            }
    
        } catch (IOException e) {
            // si hay errore
            System.err.println("Error al ejecutar o finalizar el proceso: " + e.getMessage());
            System.exit(-1);
            
        }finally{
            
            teclado.close();
            // pa cerrar el scanner
            
        }
        
    }
}
