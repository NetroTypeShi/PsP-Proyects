/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import java.io.IOException;

public class CrearProceso {
    public static void main(String[] args) {
        
       String RUTA_PROCESO =  "C:\\Windows\\notepad.exe";
       
       ProcessBuilder pb = new ProcessBuilder(RUTA_PROCESO);
       
       try{
           // pa lanzarlo
           Process process = pb.start();
           
           // espera a q termine y obtiene el código de retorno
           int retorno = process.waitFor();
           
           // muestra el code de retorno y tal
           System.out.println("La ejecución de "+RUTA_PROCESO+"devuelve "+retorno);
           
       } catch (IOException e) {
           
           // error pa salir
            System.err.println("Error al lanzar el proceso: ");
            System.exit(-1);
            
       } catch (InterruptedException e){
           
           // x si se interrumpoe
           System.err.println("El proceso fue interrumpido: ");
           System.exit(-1);
           
       }
       
    }
    
}
