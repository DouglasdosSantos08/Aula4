
package aula4;

import java.util.Scanner;


public class ExemplosDoFor {
     
    public static void main(String[] args) {
        
        
        //Contador de 1 a 10
      //  for (int i = 0; i <= 10; i++) {
       //     System.out.println(i);



       //Contador Decrescente
        //    for (int i = 10; i >= 1; i--) {
         //       System.out.println(i); 
           
         
         
         //Ler 5 Valores digitados pelo úsuario e exibe a soma total
         
   //      Scanner sc = new Scanner(System.in);
    //   int soma = 0;
     //   for (int i = 0; i < 5; i++) {
      //      System.out.println("Digite um Valor: "); 
       //     int v = sc.nextInt();
        //    soma += v; //soma = soma + v
    //    }   
        //    System.out.println("A soma dos valores é "+soma);
            
        
        
         //Exemplo 4 - Tabuada
         
  //  Scanner sc = new Scanner(System.in);
   //     System.out.println("Digite um Numero: ");
  //  int numero = sc.nextInt();
  //      for (int i = 1; i <= 10; i++) {
 //           System.out.println(numero +" x "+i+" = "+(numero*i)); 
    
            
            
     // }
   //exemplo 5 - mostrar quantos valores digitados estão
    //entre 0 e 10, após 6 digitações
      Scanner sc = new Scanner(System.in);
     int cont = 0;  
     int somaImpares = 0;
     
        for (int i = 1; i <= 6; i++) {
           System.out.println("Digite um Valor: ");
            int v = sc.nextInt();
            if (v >= 0 && v <= 10) {
                cont++;
                if (v % 2 != 0) {
                somaImpares += v;    
                    
                }
            }
        }
        System.out.println("Ao todo foram "+cont+" valores de 0 e 10");
        System.out.println("nesse intervalo, a soma dos impares foi "+somaImpares);

 
 
    }
        
}   
        
        
  
    
    

