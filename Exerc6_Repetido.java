
package aula4;

import java.util.Scanner;

public class Exerc6_Repetido {

    public static void main(String[] args) {
        
      Scanner teclado = new Scanner(System.in);
      
      int num = 0;
     String opc;
  
     
     
        System.out.println("Informe Um Caracter ou um Número");
        opc = teclado.nextLine();
        
        
        System.out.println("Informe um Número");  
        num = teclado.nextInt();
      
        
        
        
        for (int i = 0; i < num; i++) {
            
            System.out.println(" " +opc+ " Está sendo repetido o numero de vezes que foi digitado");
            
            
            
        }
        
        
        
    }

    
}
