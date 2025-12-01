
package com.mycompany.main;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class CrearProceso3 {
    public static void main(String[] args) {
        
        ProcessBuilder builder_echo = new ProcessBuilder("CMD");
            
        try {
            // Lanzar CMD
            Process proceso_echo = builder_echo.start();
            final Scanner in = new Scanner(proceso_echo.getInputStream());

            // mostra la salida de proceso
            new Thread() {
                @Override
                public void run() {
                    while (in.hasNextLine()) {
                        System.out.println(in.nextLine());
                    }
                }
            }.start();

            // Envia comandos al CMD
            PrintWriter salida = new PrintWriter(proceso_echo.getOutputStream());
            for (int i = 0; i < 10; i++) {
                salida.println("echo Iteracion " + i);
                salida.flush();
            }
            salida.close();

        } catch (IOException e) {
            System.err.println("Error");
        }
    }
    
}
