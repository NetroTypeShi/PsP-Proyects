/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;
/**
 * Clase Main del Ejercicio 1
 * Prueba la ejecución de hilos sincronizados y no sincronizados
 */
public class Main {

    public static void main(String[] args) {

        // Cambiar entre true y false para ver la diferencia
        boolean sincronizado = false;

        Counter contador = new Counter(sincronizado);

        CountingThread h1 = new CountingThread(1, 5, contador);
        CountingThread h2 = new CountingThread(2, 5, contador);

        h1.start();
        h2.start();

        try {
            h1.join();
            h2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n--- Ejecución finalizada ---");
    }
}

