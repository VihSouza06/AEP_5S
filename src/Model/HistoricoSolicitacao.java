package Model;

import Enums.Status;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HistoricoSolicitacao {
    private Status status;
    private LocalDateTime data;
    private String responsavel;
    private String comentario;

    public HistoricoSolicitacao(Status status, String responsavel, String comentario) {
        this.status = status;
        this.data = LocalDateTime.now();
        this.responsavel = responsavel;
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("[%s] %s | Responsável: %s | Obs: %s",
                data.format(formatter), status, responsavel, comentario);
    }
}
