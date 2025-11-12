/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semaforo;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author suelen
 */
public class Consumidor implements Runnable{

    Random random = new Random();
    
    int item;
    
    public void run() {

        while (true) {
            
            try {
                Semaforo.cheio.acquire();
                Semaforo.buffer.acquire();
            } catch (InterruptedException ex) {
                Logger.getLogger(Consumidor.class.getName()).log(Level.SEVERE, null, ex);
            }
           
            item = MemoriaCompartilhada.removeItem();
            Semaforo.buffer.release();
            Semaforo.vazio.release();
            
         
            try {
                Thread.sleep(2000+random.nextInt(2000));
            } catch (InterruptedException ex) {
                Logger.getLogger(Produtor.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            System.out.println("O item consumido foi: " + item);

        }

    }

    

}
