
package aula4;

import java.util.Scanner;

public class Exerc3_CalcularASoma {
    
    
    public static void main(String[] args) {
        
        
     Scanner teclado = new Scanner(System.in);
     
     int soma = 0;
     
        for (int i = 1; i < 6; i++) {
            
            System.out.println("Digite um Número: ");
            int valor = teclado.nextInt();
            soma = soma + valor;
            System.out.println("Seu Calculo é "+soma);
            
            
        }
        
        
    }
    
}
