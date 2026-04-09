package Model;

import Enums.Categoria;
import Enums.Prioridade;
import Enums.Status;

import java.util.ArrayList;
import java.util.List;

public class Solicitacao {
    private String protocolo;
    private Categoria categoria;
    private String descricao;
    private String localizacao;
    private Status status;
    private Prioridade prioridade;
    private Usuario usuario;
    private List<HistoricoSolicitacao> historico = new ArrayList<>();

    public Solicitacao
            (String protocolo, Categoria categoria, String descricao,
             String localizacao, Usuario usuario) {
        this.protocolo = protocolo;
        this.categoria = categoria;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.usuario = usuario;
        this.status = Status.ABERTO;
        this.prioridade = Prioridade.MEDIA;
        this.historico.add(new HistoricoSolicitacao
                (Status.ABERTO, "Sistema", "Solicitação registrada."));
    }

    public String getProtocolo() {
        return protocolo;
    }

    public Status getStatus() {
        return status;
    }

    public List<HistoricoSolicitacao> getHistorico() {
        return historico;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade p) {
        this.prioridade = p;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void atualizarStatus
            (Status novoStatus, String responsavel, String comentario) {
        if (comentario == null || comentario.trim().isEmpty()) {
            throw new IllegalArgumentException("Comentário é obrigatório para atualizar o status.");
        }
        this.status = novoStatus;
        historico.add
                (new HistoricoSolicitacao(novoStatus, responsavel, comentario));
    }

    @Override
    public String toString() {
        return String.format("Protocolo: %s | Status: %s | Prioridade: %s\n" +
                        "Categoria: %s | Local: %s\n" +
                        "Solicitante: %s\nDescrição: %s",
                protocolo, status, prioridade, categoria.getDescricao(),
                localizacao, usuario.getNome(), descricao);
    }

}
