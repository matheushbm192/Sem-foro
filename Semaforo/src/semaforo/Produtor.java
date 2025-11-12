/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semaforo;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
//import static javafx.application.Platform.exit;

/**
 *
 * @author suelen
 */
public class Produtor implements Runnable {

    int next_item;
    
    Random random = new Random();

    public void run() {
        

        while (true) {

           //produz um item que é um número aleatório entre 1 e 100
            next_item = random.nextInt(100) + 1;
            try {
                Thread.sleep(1000+random.nextInt(1000));
            } catch (InterruptedException ex) {
                Logger.getLogger(Produtor.class.getName()).log(Level.SEVERE, null, ex);
            }
            System.out.println("O item produzido foi: " + next_item);
            
            try {
                Semaforo.vazio.acquire();// down, checando se tem vaga para preencher. se tiver ele pega
                Semaforo.buffer.acquire();// down checando se tem buffer para preencher. se tiver ele pega
            } catch (InterruptedException ex) {
                Logger.getLogger(Produtor.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            MemoriaCompartilhada.insereItem(next_item);
            Semaforo.buffer.release();
            Semaforo.cheio.release();
            
        }
    }
}
