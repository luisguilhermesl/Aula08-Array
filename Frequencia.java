package Aula8_Array;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class Frequencia {

    public static void main(String[] args) {
        //exercício 8

        Scanner sc = new Scanner(System.in);
        System.out.println("Quantos números na lista? ");
        int tamanho = sc.nextInt();
        int[] numeros = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {
            System.out.println("Número da posição " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        // Versão Willy
        Arrays.sort(numeros);

        System.out.println("\nNumeros que se repetem: ");
        boolean encontrou = false;

        int contador = 1;

        for (int i = 1; i < tamanho; i++) {
            if (numeros[i] == numeros[i - 1]) {
                contador++;
            } else {
                if (contador > 1) {
                    System.out.println("O número " + numeros[i - 1] + " aparece " + contador + " vezes");
                    encontrou = true;
                }
                contador = 1; // reiniciar a contagem
            }
        }

//        if (contador > 1) {
//            System.out.println("O número " + numeros[tamanho - 1] + " aparece " + contador + " vezes");
//            encontrou = true;
//        }

       
        

        if(!encontrou){
            System.out.println("Nenhum número se repete");
        }

        // Versão anterior
//        System.out.println("Qual número quer contar quantas vezes repete? ");
//        int alvo = sc.nextInt();
//        int contador = 0;
//
//        for (int num : numeros) {
//            if (num == alvo) {
//                contador++;
//            }
//        }
//        System.out.println("\nO número " + alvo + " aparece " + contador + " vezes");

       

    }
}
