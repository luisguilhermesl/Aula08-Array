package Aula8_Array;

import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class ExemploArray03 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        //double[]notas = {8.5,7.0,9.2,6.5,10.0};
        
        System.out.println(" ---- Relatório de Notas da Turma ---- ");
        System.out.println("Quantas notas você deseja calcular?");
        int qtdNotas = sc.nextInt();
        
        double[]notas = new double[qtdNotas];
        
        //System.out.println("Quantidade de provas avaliadas: "+notas.length);
        
        double soma = 0;
        
        System.out.println("\nDigite as notas abaixo: ");
        
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a nota "+(i+1)+": ");
            notas[i]= sc.nextDouble(); //0 1 2
            soma += notas[i];
        }
        
        double media = soma / notas.length;
        
        System.out.println(" ------------------- ");
        System.out.println("Média final da turma: "+media);
        
        //Laço for-each
//        System.out.println("\nListando as notas rapidamente usando for-each:");
//        for(double notaAtual : notas){
//            System.out.println("-> "+notaAtual);
//        }
    }
}