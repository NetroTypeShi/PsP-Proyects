/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;
/**
 * Clase Main del Ejercicio 2
 * Crea hilos con diferentes prioridades
 */
public class MainPrioridades {

    public static void main(String[] args) {

        SimpleThread hilo1 = new SimpleThread("hilo1", Thread.MIN_PRIORITY);
        SimpleThread hilo2 = new SimpleThread("hilo2", Thread.NORM_PRIORITY);
        SimpleThread hilo3 = new SimpleThread("hilo3", Thread.MAX_PRIORITY);

        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}