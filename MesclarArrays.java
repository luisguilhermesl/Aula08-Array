package Aula8_Array;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class MesclarArrays {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
        
        // Passo 1: Receber dados do Array A
        System.out.print("Tamanho do Array A: ");
        int tamA = scanner.nextInt();
        int[] arrayA = new int[tamA];
        for (int i = 0; i < tamA; i++) {
            System.out.print("Array A - Posição " + (i+1) + ": ");
            arrayA[i] = scanner.nextInt();
        }
        
        // Passo 2: Receber dados do Array B
        System.out.print("\nTamanho do Array B: ");
        int tamB = scanner.nextInt();
        int[] arrayB = new int[tamB];
        for (int i = 0; i < tamB; i++) {
            System.out.print("Array B - Posição " + (i+1) + ": ");
            arrayB[i] = scanner.nextInt();
        }
        
        // Passo 3: Mesclar no Array C
        int[] arrayC = new int[tamA + tamB];
        
        for (int i = 0; i < tamA; i++) {
            arrayC[i] = arrayA[i]; // Array A: 10 20 30 40 50
                                   // tamA: 5
                                   // ArrayC: 10 20 30 40 50
        }
        
        for (int i = 0; i < tamB; i++) {
            arrayC[tamA + i] = arrayB[i];  // Array B: 60 70 80 90 10
                                           // tamB: 5
                                           // ArrayC: 10 20 30 40 50 + 60 70 80 90 10
        }
        
        // Passo 4: Exibir resultado
        System.out.println("\nSucesso! Arrays mesclados: " + Arrays.toString(arrayC));
        scanner.close();
    }
}