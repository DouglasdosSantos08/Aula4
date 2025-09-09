
package aula4;

import java.util.Scanner;


public class exerc8_calcularmedia {
    
    public static void main(String[] args) {
        
        
       Scanner teclado = new Scanner(System.in); 
        
        
   String nome;
       double nota = 0;
   double soma = 0;
     double idade;
       
        System.out.println("Informe seu nome");
        nome = teclado.nextLine();
        
        for (int i = 0; i < 5; i++) {
            System.out.println("Digite sua idade");
            idade = teclado.nextDouble();
        
            soma = soma + idade; 
            
        }
        
      
           idade = soma / 5;
              System.out.printf("Seu Calculo de Média de idades e de: %.2f%n",idade);
              
        
        
    }
    
}