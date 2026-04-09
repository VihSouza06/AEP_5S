package Menu;

import Enums.Categoria;
import Service.SolicitacaoService;
import Model.Usuario;

import java.util.Scanner;

public class CidadaoMenu {

    public static void menuCidadao(Scanner scanner, SolicitacaoService servico){
        int opcaoCidadao = -1;

        while (opcaoCidadao != 0){
            System.out.println("\n------ MENU CIDADÃO ------");
            System.out.println("1. Registrar Nova Solicitação");
            System.out.println("2. Acompanhar por Protocolo");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");

            try {
                opcaoCidadao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcaoCidadao){
                case 1:
                    criarSolicitacao(scanner, servico);
                    break;
                case 2:
                    consultar(scanner, servico);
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

    private static void criarSolicitacao(Scanner scanner, SolicitacaoService servico) {
        System.out.println("\nCategorias disponíveis:");
        Categoria[] categorias = Categoria.values();
        for (int i = 0; i < categorias.length; i++) {
            System.out.printf("%d. %s\n", i + 1, categorias[i].getDescricao());
        }

        try {
            System.out.print("Selecione o número da categoria: ");
            int catIdx = Integer.parseInt(scanner.nextLine()) - 1;
            Categoria categoria = categorias[catIdx];

            System.out.print("Descrição do problema: ");
            String descricao = scanner.nextLine();
            System.out.print("Localização (Bairro/Rua): ");
            String localizacao = scanner.nextLine();
            System.out.print("Deseja anonimato? (s/n): ");
            boolean anonimo = scanner.nextLine().equalsIgnoreCase("s");

            String nome = "Anônimo";
            if (!anonimo) {
                System.out.print("Seu nome: ");
                nome = scanner.nextLine();
            }

            Usuario usuario = new Usuario(nome, anonimo);
            String protocolo = servico.criarSolicitacao(categoria, descricao, localizacao, usuario);
            System.out.println("\nSOLICITAÇÃO REGISTRADA COM SUCESSO!");
            System.out.println("SEU PROTOCOLO É: " + protocolo);
        } catch (Exception e) {
            System.out.println("Erro ao criar solicitação: " + e.getMessage());
        }
    }

    //Perguntar sobre isto
    private static void consultar(Scanner scanner, SolicitacaoService servico) {
        System.out.print("Digite o número do protocolo: ");
            String numProtocolo = scanner.nextLine();
            servico.buscarPorProtocolo(numProtocolo).ifPresentOrElse(
                sol -> {
                    System.out.println("\n--- DETALHES ---");
                    System.out.println(sol);
                    System.out.println("\n--- HISTÓRICO ---");
                    sol.getHistorico().forEach(System.out::println);
                },
                () -> System.out.println("Protocolo não encontrado.")
            );
    }
}
