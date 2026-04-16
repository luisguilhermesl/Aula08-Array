package Aula8_Array;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 * 
 * exer 9
 */
public class SubstituirNegativos {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Quantos valores deseja inserir? ");
        int tamanho = sc.nextInt();
        
        int[]valores = new int[tamanho];
        
        System.out.println("Dica: Digite alguns números negativos!!");
        
        for (int i = 0; i < tamanho; i++) {
            System.out.println("Valor "+(i+1)+": ");
            valores[i] = sc.nextInt();
            
            if(valores[i] < 0){
                valores[i] = 0;
            }
        }
        
        // Sout com formatação
        System.out.println("Array processado (negativos zerados): " +Arrays.toString(valores));
        
        // sout com for em formato de lista
        for(int valor : valores){
            System.out.println(valor);
        }
        
    }
}