package Aula8_Array;

import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class BuscaElemento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Qual será o tamanho da lista? ");
        int tamanho = sc.nextInt();
        int[]numeros = new int[tamanho];
        
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Digite um número para a posição "+(i+1)+": ");
            numeros[i] = sc.nextInt();
        }
        
        System.out.println("Qual o número que você está procurando na lista? ");
        int elemento = sc.nextInt();
        
        boolean encontrado = false;
        for(int numero : numeros){ 
            if(numero == elemento){
                encontrado = true;
                break;
//            }else{
//                System.out.println("Número não está na lista");
//                encontrado = ;
            }
        }
        System.out.println("Elemento "+elemento+" encontrado");
    }
}