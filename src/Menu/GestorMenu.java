package Menu;

import Enums.Categoria;
import Enums.Prioridade;
import Enums.Status;
import Model.Solicitacao;
import Service.SolicitacaoService;

import java.util.ArrayList;
import java.util.List;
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
                    listarDemandas(scanner, servico);
                    break;
                case 2:
                    atualizarProtocolo(scanner, servico);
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

    private static void listarDemandas(Scanner scanner, SolicitacaoService servico) {
        System.out.println("\n--- OPÇÕES DE LISTAGEM ---");
        System.out.println("1. Listar Todas");
        System.out.println("2. Filtrar por Prioridade (ALTA, MEDIA, BAIXA)");
        System.out.println("3. Filtrar por Categoria");
        System.out.println("4. Filtrar por Bairro");
        System.out.print("Escolha: ");

        int opcao = Integer.parseInt(scanner.nextLine());
        List<Solicitacao> lista;

        switch (opcao) {
            case 2:
                System.out.print("Digite a Prioridade: ");
                lista = servico.listarComFiltros(Prioridade.valueOf(scanner.nextLine().toUpperCase()), null, null);
                break;
            case 3:
                System.out.print("Digite a Categoria: ");
                lista = servico.listarComFiltros(null, Categoria.valueOf(scanner.nextLine().toUpperCase()), null);
                break;
            case 4:
                System.out.print("Digite o Bairro: ");
                lista = servico.listarComFiltros(null, null, scanner.nextLine());
                break;
            default:
                lista = new ArrayList<>(servico.listarTodas());
                break;
        }

        for (Solicitacao s : lista) {
            System.out.println("------------------------------");
            System.out.println(s);
        }
    }

    private static void atualizarProtocolo(Scanner scanner, SolicitacaoService servico) {
        System.out.print("Protocolo da demanda: ");
        String numProtocolo = scanner.nextLine();

        servico.buscarPorProtocolo(numProtocolo).ifPresentOrElse(sol -> {
            System.out.println("\n--- ATUALIZANDO DEMANDA ---");
            System.out.println("Status atual: " + sol.getStatus());
            System.out.println("Prioridade atual: " + sol.getPrioridade());

            try {
                // Atualização de Status
                System.out.println("\nNovos status disponíveis:");
                Status[] statuses = Status.values();
                for (int i = 0; i < statuses.length; i++) {
                    System.out.printf("%d. %s\n", i + 1, statuses[i]);
                }
                System.out.print("Selecione o novo status: ");
                int stIdx = Integer.parseInt(scanner.nextLine()) - 1;
                Status novoSt = statuses[stIdx];

                // Atualização de Prioridade
                System.out.println("\nPrioridades disponíveis:");
                Prioridade[] prioridades = Prioridade.values();
                for (int i = 0; i < prioridades.length; i++) {
                    System.out.printf("%d. %s\n", i + 1, prioridades[i]);
                }
                System.out.print("Selecione a nova prioridade: ");
                int prIdx = Integer.parseInt(scanner.nextLine()) - 1;
                sol.setPrioridade(prioridades[prIdx]);

                //Adicionar Comentario
                System.out.print("\nSeu nome (Servidor): ");
                String responsavel = scanner.nextLine();
                System.out.print("Comentário/Justificativa: ");
                String comentario = scanner.nextLine();

                sol.atualizarStatus(novoSt, responsavel, comentario);
                System.out.println("\nDEMANDA ATUALIZADA COM SUCESSO!");
            } catch (Exception e) {
                System.out.println("Erro ao atualizar: " + e.getMessage());
            }
        }, () -> System.out.println("Protocolo não encontrado."));
    }
}
