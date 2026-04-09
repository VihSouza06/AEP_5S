package Service;

import Enums.Categoria;
import Enums.Status;
import Model.Solicitacao;
import Model.Usuario;

import java.util.*;

public class SolicitacaoService {
    private Map<String, Solicitacao> solicitacoes = new HashMap<>();

    public String criarSolicitacao(Categoria categoria, String descricao,
                                   String local, Usuario usuario) {
        String protocolo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Solicitacao s = new Solicitacao(protocolo, categoria, descricao, local, usuario);
        solicitacoes.put(protocolo, s);
        return protocolo;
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
