package Service;

import Enums.Categoria;
import Enums.Prioridade;
import Enums.Status;
import Model.Solicitacao;
import Model.Usuario;

import java.util.*;

public class SolicitacaoService {
    private Map<String, Solicitacao> solicitacoes = new HashMap<>();

    public String criarSolicitacao(Categoria categoria, String descricao,
                                   String endereco, Usuario usuario) {
        String protocolo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Solicitacao solicitacao = new Solicitacao(protocolo, categoria, descricao, endereco, usuario);
        solicitacoes.put(protocolo, solicitacao);
        return protocolo;
    }

    public List<Solicitacao> listarComFiltros(Prioridade prioridade, Categoria categoria, String endereco) {
        List<Solicitacao> filtradas = new ArrayList<>();
        for (Solicitacao solicitacao : solicitacoes.values()) {
            boolean prioridadeValida = (prioridade == null || solicitacao.getPrioridade() == prioridade);
            boolean categoriaValida = (categoria == null || solicitacao.getCategoria() == categoria);
            boolean enderecoValidado = (endereco == null || solicitacao.getEndereco().equalsIgnoreCase(endereco));

            if (prioridadeValida && categoriaValida && enderecoValidado) {
                filtradas.add(solicitacao);
            }
        }
        return filtradas;
    }

    public Collection<Solicitacao> listarTodas() {
        return solicitacoes.values();
    }

    public Optional<Solicitacao> buscarPorProtocolo(String protocolo) {
        if (protocolo == null) return Optional.empty();
        return Optional.ofNullable(solicitacoes.get(protocolo.toUpperCase()));
    }

    public void atualizarStatus(String protocolo, Status novoStatus,
                                String responsavel, String comentario) {
        buscarPorProtocolo(protocolo)
                .orElseThrow(() -> new NoSuchElementException("Protocolo não encontrado."))
                .atualizarStatus(novoStatus, responsavel, comentario);
    }
}
