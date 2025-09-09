
package aula4;

import java.util.Scanner;


public class Exerc9_MaiorEMenor {
    
    public static void main(String[] args) {
        
         Scanner teclado = new Scanner(System.in);
         
        System.out.println("Digite o numero 1: ");
        double numero = teclado.nextDouble();
        double maior = numero;
        double menor = numero;
        
        for (int i = 2; i <= 7; i++) {
             System.out.println("Digite o numero "+i+" :");
        numero = teclado.nextDouble();
        if (numero > maior) {
            maior = numero;
        } 
        if (numero < menor) {
        menor = numero;                 
        }
    
         }
    System.out.println("O maior valor é: "+maior);
        System.out.println("o menor valor é: "+menor);
    
}
}