package Menu;

import java.util.Scanner;
import Service.SolicitacaoService;

public class MenuPrincipal {
    Scanner scanner = new Scanner(System.in);
    private SolicitacaoService servico = new SolicitacaoService();

    public void menuPrincipal() {
        int opcaoMenu = -1;

        while (opcaoMenu != 0) {
            System.out.println("\n------ PROTOCOLA -------");
            System.out.println("1. Portal Cidadão");
            System.out.println("2. Portal Gestor");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcaoMenu = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcaoMenu) {
                case 1:
                    CidadaoMenu.menuCidadao(scanner, servico);
                    break;
                case 2:
                    GestorMenu.menuGestor(scanner, servico);
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }
        scanner.close();
    }
}
