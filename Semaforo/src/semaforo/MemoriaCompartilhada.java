/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package semaforo;

import java.util.Random;

/**
 *
 * @author suelen
 */
public class MemoriaCompartilhada {

    /**
     * @param args the command line arguments
     */
    
    static int BUFFER_SIZE = 3;
    private static int [] BUFFER = new int [BUFFER_SIZE]; 
    private static int in = 0; //aponta para próxima posiçao livre
    private static int out = 0; //primeira posição preenchida
    
    
    
    public static  int removeItem(){
        
        int nextItemAConsumir = BUFFER[out];
        out = (out + 1) % BUFFER.length;
        
        return nextItemAConsumir;
        
    }
    
public static  void insereItem(int item){
    BUFFER[in] = item;
        in = (in + 1) % BUFFER.length;
    }
    
}
