package com.mycompany.conductorconsumidor;


import java.util.concurrent.Semaphore;

public class Buffer {
   
    public int contenido;   
    private Semaphore semaforoGet = new Semaphore(0);
    private Semaphore semaforoPut = new Semaphore(1);
       
    public int get(){
        
        try{
            
            semaforoGet.acquire();
            
        }catch (InterruptedException e){   
            
            Thread.currentThread().interrupt();
            
        }
        
        int valor = contenido;
        semaforoPut.release();
        return valor;
        
    }
    
    public void put(int valor){
        try{
            semaforoPut.acquire();
        } catch (InterruptedException e){
        Thread.currentThread().interrupt(); 
        }

        contenido = valor;

        
        semaforoGet.release();
    }
    
}
