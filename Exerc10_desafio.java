
package aula4;

import java.util.Random;
import java.util.Scanner;


public class Exerc10_desafio {
    
    public static void main(String[] args) {
        
        
        Random aleatorio = new Random();
         Scanner teclado = new Scanner(System.in);
         
        int numero = aleatorio.nextInt(101); // (100) +1; de 1 a 100 - (100); de 0 a 99
        int tentativas = 0; // 7
        int palpite = 0;
        
        System.out.println("Tente adivinhar o número entre 1 e 100");
         for (tentativas = 1; tentativas <= 7; tentativas++) {
             System.out.println("Tentativa "+tentativas+" :");
             palpite = teclado.nextInt();
             
             if (palpite == numero) {
                 System.out.println("Parabens! você acertou em "+tentativas+" tentativas.");
             break; //vai sair do laço de repetição se acertar o numero
         }else if(palpite < numero) {
                System.out.println("O numero é MAIOR"); 
                 }else{
                 System.out.println("O numero e MENOR");
         
         
         
         
         
        }
  if (palpite != numero) {
      System.out.println("Você não conseguiu adivinhar \nO numero era "+numero);
      
  }       
    
    }
    
        
        
        
    }
    }
