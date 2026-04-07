package Crud;

import java.util.Scanner;

public class GestorCrud {

    public static void menuGestor(Scanner scanner){
        int opcaoGestor;

        do{
            System.out.println("------MENU GESTOR-------");
            System.out.println("1. ");
            System.out.println("2. ");
            System.out.println("0. Sair");
            System.out.printf("Escolha uma opcao: ");

            opcaoGestor = Integer.parseInt(scanner.nextLine());

            switch(opcaoGestor){
                case 1:
                    System.out.println("1. ");
                case 2:
                    System.out.println("2. ");
                case 0: System.out.println("Voltando ao menu principal...");
                default: System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcaoGestor != 0);

    }
}
