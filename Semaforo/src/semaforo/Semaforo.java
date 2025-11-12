/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semaforo;


import java.util.concurrent.Semaphore;

/**
 *
 * @author suelen
 */
public class Semaforo {
    
    
    static Semaphore buffer = new Semaphore(1); // protege a regiao critica, cordena o acesso ao buffer
    static Semaphore vazio = new Semaphore(MemoriaCompartilhada.BUFFER_SIZE); // cordena quais buffers estão vazios
    static Semaphore cheio = new Semaphore(0);// conta quantos itens estao cheios
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Produtor p = new Produtor ();
        new Thread(p).start();
        
        Consumidor c = new Consumidor ();
        new Thread(c).start();
    }
    
}
