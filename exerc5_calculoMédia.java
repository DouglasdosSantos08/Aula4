
package aula4;

import java.util.Scanner;

public class exerc5_calculoMédia {
    
    public static void main(String[] args) {
        
        
       Scanner teclado = new Scanner(System.in);
       
       String nome;
       double nota = 0;
       double soma = 0;
       double media = 0;
       
        System.out.println("Informe o nome do Aluno");
        nome = teclado.nextLine();
        
        for (int i = 1; i < 6; i++) {
            System.out.println("Digite suas 5 notas");
            nota = teclado.nextDouble();
        
          soma = soma + nota;    
            
        }
        
           media = soma / 5;
              System.out.printf("Seu Calculo de Média e de: %.2f%n",media);
              
        
        
    }
    
}
