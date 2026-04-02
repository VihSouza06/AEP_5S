package Crud;

import java.util.Scanner;

public class CidadaoCrud {

    public static void menuCidadao(Scanner scanner){
        int opcaoCidadao;

        do{
            System.out.println("------MENU CIDADÃO-------");
            System.out.println("1. ");
            System.out.println("2. ");
            System.out.println("0. Sair");
            System.out.printf("Escolha uma opcao: ");

            opcaoCidadao = Integer.parseInt(scanner.nextLine());

            switch (opcaoCidadao){
                case 1: System.out.println("Teste");
                case 2: System.out.println("Teste");
                case 0: System.out.println("Voltando ao menu principal...");
                default: System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcaoCidadao != 0);
    }
}
