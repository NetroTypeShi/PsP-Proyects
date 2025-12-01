/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;
/**
 * Clase SimpleThread
 * Hilo que muestra su nombre y prioridad.
 */
public class SimpleThread extends Thread {

    /**
     * Constructor que recibe un nombre y una prioridad
     */
    public SimpleThread(String nombre, int prioridad) {
        super(nombre);
        setPriority(prioridad);
    }

    @Override
    public void run() {
        System.out.println("Ejecutando " + getName() +
                           " con prioridad " + getPriority());
    }
}
