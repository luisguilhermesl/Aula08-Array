/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Aula8_Array;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class InverterNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Quantos números você quer no Array?");
        int qtd = sc.nextInt();
        sc.nextLine();
        
        String[]numero = new String[qtd];
        
        for (int i = 0; i < qtd; i++) {
            System.out.println("Digite o número "+(i+1)+" :");
            numero[i] = sc.nextLine();
        }
        
        
//        System.out.println("Digite uma palavra para ser invertida: ");
//        String palavra = sc.nextLine(); // p a l a v r a
        
        StringBuilder numeros = new StringBuilder(numero.length);
        numeros.reverse();
        
        String numerosInvertidos = numero.toString();
        
        //System.out.println("Palavra invertida: "+Arrays.parse(numerosInvertidos));
        
//        for(String numsInv : numerosInvertidos){
//            System.out.println(numsInv);
//        }
        
    }
    
}
