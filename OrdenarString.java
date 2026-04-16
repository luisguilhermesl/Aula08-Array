package Aula8_Array;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */ 
public class OrdenarString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantas palavras você quer ordenar?");
        int qtd = sc.nextInt();
        sc.nextLine();
        
        String[]palavra = new String[qtd];
        
        for (int i = 0; i < qtd; i++) {
            System.out.println("Digite a palavra "+(i+1)+" :");
            palavra[i] = sc.nextLine();
        }
        
        //Ele pega as palavras e as organizar em ordem alfabética automaticamente
        Arrays.sort(palavra);
                                                   //Formata a lista de palavras [item 1,item 2...]
        System.out.println("Array ordenado em ordem alfabética: "+Arrays.toString(palavra));
    }
}