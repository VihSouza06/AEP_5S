package Crud;

import java.util.Scanner;

public class ServidorCrud {

    public static void menuServidor(Scanner scanner){
        int opcaoServidor;

        do{
            System.out.println("------MENU SERVIDOR-------");
            System.out.println("1. ");
            System.out.println("2. ");
            System.out.println("0. Sair");
            System.out.printf("Escolha uma opcao: ");

            opcaoServidor = Integer.parseInt(scanner.nextLine());

            switch(opcaoServidor){
                case 1:
                    System.out.println("1. ");
                case 2:
                    System.out.println("2. ");
                case 0: System.out.println("Voltando ao menu principal...");
                default: System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcaoServidor != 0);

    }
}
