package Menu;

import Enums.Status;
import Service.SolicitacaoService;

import java.util.Scanner;

public class GestorMenu {
    public static void menuGestor(Scanner scanner, SolicitacaoService servico) {
        int opcaoGestor = -1;

        while (opcaoGestor != 0) {
            System.out.println("\n------ MENU GESTOR ------");
            System.out.println("1. Listar Todas as Demandas");
            System.out.println("2. Atualizar Status de Demanda");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");

            try {
                opcaoGestor = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida.");
                continue;
            }

            switch (opcaoGestor) {
                case 1:
                    listarDemandas(servico);
                    break;
                case 2:
                    atualizarStatus(scanner, servico);
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }

    private static void listarDemandas(SolicitacaoService servico) {
        System.out.println("\n--- LISTA DE DEMANDAS ---");
        if (servico.listarTodas().isEmpty()) {
            System.out.println("Nenhuma demanda registrada.");
        } else {
            servico.listarTodas().forEach(s -> {
                System.out.println("------------------------------");
                System.out.println(s);
            });
        }
    }

    private static void atualizarStatus(Scanner scanner, SolicitacaoService servico) {
        System.out.print("Protocolo da demanda: ");
        String numProtocolo = scanner.nextLine();

        servico.buscarPorProtocolo(numProtocolo).ifPresentOrElse(sol -> {
            System.out.println("Status atual: " + sol.getStatus());
            System.out.println("Novos status disponíveis:");
            Status[] statuses = Status.values();
            for (int i = 0; i < statuses.length; i++) {
                System.out.printf("%d. %s\n", i + 1, statuses[i]);
            }

            try {
                System.out.print("Selecione o novo status: ");
                int stIdx = Integer.parseInt(scanner.nextLine()) - 1;
                Status novoSt = statuses[stIdx];

                System.out.print("Seu nome (Servidor): ");
                String responsavel = scanner.nextLine();
                System.out.print("Comentário/Justificativa: ");
                String comentario = scanner.nextLine();

                sol.atualizarStatus(novoSt, responsavel, comentario);
                System.out.println("Status atualizado com sucesso!");
            } catch (Exception e) {
                System.out.println("Erro ao atualizar: " + e.getMessage());
            }
        }, () -> System.out.println("Protocolo não encontrado."));
    }
}
