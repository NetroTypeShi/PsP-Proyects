/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject1;
/**
 * Clase Counter
 * Representa un contador que puede trabajar de forma sincronizada o no.
 */
public class Counter {

    private boolean sincronizado;

    /**
     * Constructor que recibe si el acceso será sincronizado o no.
     * @param sincronizado true = usar método sincronizado, false = no usarlo
     */
    public Counter(boolean sincronizado) {
        this.sincronizado = sincronizado;
    }

    public boolean isSincronizado() {
        return sincronizado;
    }

    /**
     * Método sincronizado.
     * Imprime números de 0 a n indicando inicio y fin del hilo.
     */
    public synchronized void mostrarNumerosSincronizados(int id, int n) {
        System.out.println("Inicio del hilo (sincronizado): " + id);

        for (int i = 0; i <= n; i++) {
            System.out.println("Hilo " + id + " -> " + i);
        }

        System.out.println("Fin del hilo (sincronizado): " + id);
    }

    /**
     * Mismo método que el anterior pero sin synchronized.
     */
    public void mostrarNumerosNoSincronizados(int id, int n) {
        System.out.println("Inicio del hilo (NO sincronizado): " + id);

        for (int i = 0; i <= n; i++) {
            System.out.println("Hilo " + id + " -> " + i);
        }

        System.out.println("Fin del hilo (NO sincronizado): " + id);
    }
}
