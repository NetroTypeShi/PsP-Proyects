package com.mycompany.conductorconsumidor;

public class Main {
    public static void main(String[] args){
        final int dormirProductor = 1000;
        final int dormirConsumidor = 1000;
        
        Buffer almacen = new Buffer();
        
        Productor p = new Productor(almacen, dormirProductor);
        
        Consumidor c = new Consumidor(almacen, dormirConsumidor);
        
        p.start();
        c.start();
    }
}
