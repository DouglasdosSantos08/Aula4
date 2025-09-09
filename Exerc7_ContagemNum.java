
package aula4;

import java.util.Scanner;


public class Exerc7_ContagemNum {
    
    public static void main(String[] args) {
   
        Scanner teclado = new Scanner(System.in);
        
  double inic,increme, fin;
       
  
    
        System.out.println("Digite um número inicial");
        inic = teclado.nextDouble();
  
        System.out.println("Digite um número final");
        fin = teclado.nextDouble();
        
        System.out.println("Digite um Incremento");
        increme = teclado.nextDouble();
        System.out.println("");
        
        for (double i = inic; i <= fin; i+= increme) {

            System.out.println(i);         
            
            
            
        }
        
    }
    
}
