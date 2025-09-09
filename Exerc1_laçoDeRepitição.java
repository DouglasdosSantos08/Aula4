
package aula4;

import java.util.Scanner;


public class Exerc1_laçoDeRepitição {
    
    public static void main(String[] args) {
        
      Scanner teclado = new Scanner(System.in);
      
      int numero;
      
        System.out.println("Digite um Número");
        numero = teclado.nextInt();
      
        for (int i = 0; i < 11; i++) {
            
           System.out.println(numero +" x "+i+" = "+(numero*i));  
            
            
        }
      
        
    }
    
}
