package com.mycompany.conductorconsumidor;

public class Consumidor extends Thread {
    
    public Buffer almacen;
    private int dormir;
    
    
    public Consumidor(Buffer almacen, int dormir){
        this.dormir = dormir;
        this.almacen = almacen;
    }
    
    
    @Override
    public void run(){
        for(int i = 0; i<= 10; i++){
            
            int valor = almacen.get();
            System.out.println("Consumidor saca: " + valor);
            try{
                
                sleep(dormir);
            }catch(InterruptedException e){
                
                System.out.println("Error en el consumidor: " + e.toString());  
            }
        }
    }
    
}
