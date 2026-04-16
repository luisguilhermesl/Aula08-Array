package Aula8_Array;

import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class InverterPalavra {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Digite uma palavra para ser invertida: ");
        String palavra = sc.nextLine(); // p a l a v r a
        
        StringBuilder palavras = new StringBuilder(palavra);
        palavras.reverse();
        
        
//        char[] caracter = palavra.toCharArray(); // p a l a v r a
//        
//        
//        for (int i = 0; i < caracter.length / 2; i++) {
//            char temp = caracter[i]; // 
//            caracter[i] = caracter[caracter.length - 1 - i]; // p a l a a r v
//            caracter[caracter.length -1 -i] = temp;
//        }
        String palavraInvertida = palavras.toString();
        System.out.println("Palavra invertida: "+palavraInvertida);
    }
}