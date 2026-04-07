import Crud.CidadaoCrud;
import Crud.GestorCrud;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcaoMenu = -1;

        while (opcaoMenu != 0){
            System.out.println("------ MENU ------");
            System.out.println("1. Sou Cidadão");
            System.out.println("2. Sou Gestor");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcaoMenu = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcaoMenu){
                case 1:
                    CidadaoCrud.menuCidadao(scanner);
                case 2:
                    GestorCrud.menuGestor(scanner);
                case 0:
                    System.out.println("Voltando ao menu principal...");
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        scanner.close();
    }
}
