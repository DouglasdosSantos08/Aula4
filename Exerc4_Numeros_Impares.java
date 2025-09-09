
package aula4;

import java.util.Scanner;


public class Exerc4_Numeros_Impares {
    
    public static void main(String[] args) {
        
       Scanner teclado = new Scanner(System.in);
     int cont = 0;  
     int somaImpares = 0;
     
        for (int i = 1; i <= 6; i++) {
           System.out.println("Digite um Valor: ");
            int valor = teclado.nextInt();
            if (valor >= 0 && valor <= 10) {
                cont++;
                if (valor % 2 != 0) {
                somaImpares = valor + somaImpares;    
                    
                }
            }
        }
        System.out.println("Ao todo foram "+cont+" valores de 0 e 10");
        System.out.println("nesse intervalo, a soma dos impares foi "+somaImpares);

 
 
    }
        
}   
