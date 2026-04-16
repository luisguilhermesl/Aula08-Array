package Aula8_Array;

import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class ExemploArrayComScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];
        
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o valor para o índice "+i+" :");
            numeros[i] = sc.nextInt();
        }
        
        System.out.println("\nValores armazenados no array: ");
        
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Elementos no índice "+i+" :"+numeros[i]);
        }
    }
}