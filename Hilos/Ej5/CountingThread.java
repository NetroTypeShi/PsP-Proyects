/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;

/**
 * Clase CountingThread
 * Extiende Thread y ejecuta métodos de Counter dependiendo de si están sincronizados o no.
 */
public class CountingThread extends Thread {

    private int id;
    private int n;
    private Counter counter;

    /**
     * Constructor del hilo
     */
    public CountingThread(int id, int n, Counter counter) {
        this.id = id;
        this.n = n;
        this.counter = counter;
    }

    @Override
    public void run() {
        if (counter.isSincronizado()) {
            // Llamada al método sincronizado de la actividad
            counter.mostrarNumerosSincronizados(id, n);
        } else {
            counter.mostrarNumerosNoSincronizados(id, n);
        }
    }
}

