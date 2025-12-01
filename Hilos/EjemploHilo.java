/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

public class EjemploHilo extends Thread {
    
    public void run() {
        
        System.out.println("HILO EJECUTANDOSE BOOOOOOOYYYYYYYYY");
        
    }

    public static void main(String[] args) {
        
        EjemploHilo hilo = new EjemploHilo();

        hilo.start();
    }
}

