/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projeto.calculadora.inteligente;
import java.util.Scanner;
/**
 *
 * @author David
 */
public class ProjetoCalculadoraInteligente {

    public static void main(String[] args) {
  Scanner enterScanner=new Scanner(System.in); /** prepara para ler o teclado **/
   
  
int a;  /** usado para armazenar um numeero inteiro representado pela letra a **/
int b;  /** usado para armazenar um numero inteiro representado pela letra b **/


System.out.println("digite o primeiro numero"); /** linha de codigo que da um out para o usuario digitar o primeiro numero  * */
a = enterScanner.nextInt(); /** armazena o numero na letra a **/
  

System.out.println("digite o primeiro numero"); /** linha de codigo que da um out para o usuario digitar o segundo numero  * */
b = enterScanner.nextInt(); /**armazena o numero na letra b **/

int c;     /** cria uma nova letra **/
          c=a*b;     /** da significado para a letra onde c = a vezes o valor de b**/      
          
          System.out.println("resultado da multiplicação" + c); /** motra o resultado da conta interpretada por a+b=c **/
          
     /** agora começa o principal motivo do projeto, o if else, montei essa calculadora para um melhor compreendimento do conteúdo**/
     
     if (c>1000) {
         System.out.println("o numero é maior que 1000"); /** o ">" representa que c é maior que o valor 1000       *   */
     }
    if (c<1000){
       System.out.println("o numero é menor que 1000"); /** o "<" representa que o c é menor que o valor 1000    *  */
    }
     if (c==1000) {
        System.out.println("o numero é igual a 1000 "); /** sinal de "==" é usado para representar igualdade do valor calculado e de 1000      *   */
     }
     
     if (c!=1000) {
        System.out.println("o numero é diferente de 1000"); /** o != representa o valor diferente de 1000 **/
        
        
       if  (c>=1000) {
           System.out.println("o valor é maior/igual"); /**se o valor é igual ou diferente de 1000 aparecera uma mensagem na tela **/
           
           if (c<=1000) {
               System.out.println("o valor é menor/igual que 1000");
                   
                   
                   
       }
                }
   
     
     
     
     
     }
          
  
    }






}
