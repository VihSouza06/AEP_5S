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
            System.out.println("\n------ PORTAL GESTOR ------");
            System.out.println("1. Listar Todas as Demandas");
            System.out.println("2. Atualizar Status de Demanda");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");

            try {
                opcaoGestor = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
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
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }
    }

    private static void listarDemandas(Scanner scanner, SolicitacaoService servico) {
        System.out.println("\n------ LISTAR DEMANDAS ------");
        System.out.println("1. Listar Todas as Demandas");
        System.out.println("2. Filtrar por Prioridade (ALTA, MEDIA, BAIXA)");
        System.out.println("3. Filtrar por Categoria");
        System.out.println("4. Filtrar por Bairro");
        System.out.print("Escolha: ");

        int opcaoListar = Integer.parseInt(scanner.nextLine());
        List<Solicitacao> listaDemandas;

        switch (opcaoListar) {
            case 2:
                System.out.print("Digite a Prioridade: ");
                listaDemandas = servico.listarComFiltros
                        (Prioridade.valueOf(scanner.nextLine().toUpperCase()), null, null);
                break;
            case 3:
                System.out.print("Digite a Categoria: ");
                listaDemandas = servico.listarComFiltros
                        (null, Categoria.valueOf(scanner.nextLine().toUpperCase()), null);
                break;
            case 4:
                System.out.print("Digite o Bairro: ");
                listaDemandas = servico.listarComFiltros
                        (null, null, scanner.nextLine());
                break;
            default:
                listaDemandas = new ArrayList<>(servico.listarTodas());
                break;
        }

        for (Solicitacao s : listaDemandas) {
            System.out.println("------------------------------");
            System.out.println(s);
        }
    }

    private static void atualizarProtocolo(Scanner scanner, SolicitacaoService servico) {
        System.out.print("Protocolo da demanda: ");
        String numProtocolo = scanner.nextLine();

        servico.buscarPorProtocolo(numProtocolo).ifPresentOrElse(sol -> {
            System.out.println("\n------ ATUALIZANDO DEMANDA ------");
            System.out.println("Status atual: " + sol.getStatus());
            System.out.println("Prioridade atual: " + sol.getPrioridade());

            try {
                // Atualização de Status
                System.out.println("\nStatus disponíveis:");
                Status[] statuses = Status.values();
                for (int i = 0; i < statuses.length; i++) {
                    System.out.printf("%d. %s\n", i + 1, statuses[i]);
                }

                System.out.print("Selecione o status: ");
                int idxStatus = Integer.parseInt(scanner.nextLine()) - 1;
                Status novoStatus = statuses[idxStatus];

                // Atualização de Prioridade
                System.out.println("\nPrioridades disponíveis:");
                Prioridade[] prioridades = Prioridade.values();
                for (int i = 0; i < prioridades.length; i++) {
                    System.out.printf("%d. %s\n", i + 1, prioridades[i]);
                }
                System.out.print("Selecione a prioridade: ");
                int idxPrioridades = Integer.parseInt(scanner.nextLine()) - 1;
                sol.setPrioridade(prioridades[idxPrioridades]);

                //Adicionar Comentario
                System.out.print("\nInsira seu nome: ");
                String responsavel = scanner.nextLine();
                System.out.print("Insira o comentário: ");
                String comentario = scanner.nextLine();

                sol.atualizarStatus(novoStatus, responsavel, comentario);
                System.out.println("\nDEMANDA ATUALIZADA COM SUCESSO!");
            } catch (Exception e) {
                System.out.println("Erro ao atualizar: " + e.getMessage());
            }
        }, () -> System.out.println("Protocolo não encontrado."));
    }
}
