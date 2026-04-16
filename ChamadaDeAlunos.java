package Aula8_Array;

import java.util.Scanner;

/**
 *
 * @author LUISGUILHERMEDESOUZA
 */
public class ChamadaDeAlunos {
    public static void main(String[] args) {
        
        //String[] alunos = {"José","Pablo","Willy","Derick"};
        
        Scanner sc = new Scanner(System.in);
        
        String[] alunos = new String[3];
                
        System.out.println("-- Cadastro de Alunos -- ");
        System.out.println("Você tem "+alunos.length+" vagas na turma");
        
//        System.out.println(" -- Lista de Chamada -- ");
//        System.out.println("Total de alunos matriculados: "+alunos.length);
        System.out.println(" ----------------------------------------- ");
        
        for (int i = 0; i < alunos.length; i++) {
            //System.out.println("Número "+(i+1)+ ": "+alunos[i]);
            System.out.println("Digite o nome do "+(i+1)+"º aluno: ");
            alunos[i]= sc.nextLine();
        }
        
       // System.out.println("\n[aviso] O aluno 'Dérick' foi transferido. 'Bryan' ocupou a vaga");
       // alunos[3] = "Bryan";
        
        System.out.println(" -- Nova lista atualizada da chamada -- ");
        for(String nomeAtual : alunos){
            System.out.println("- "+nomeAtual);
        }
        
        
    }
    
}
