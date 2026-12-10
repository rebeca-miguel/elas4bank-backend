package com.example.elas4bank.dto;

import com.example.elas4bank.model.CanalAprovacao;
import com.example.elas4bank.model.TipoTransacao;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransacaoRequestDTO(
        @NotNull(message = "O tipo da transação é obrigatório")
        TipoTransacao tipo,

        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor da transação deve ser maior que zero")
        BigDecimal valor,

        String descricao,

        String contaOrigem,

        String contaDestino,

        // Aprovação pela atendente: só vale com a identidade e a autorização da cliente confirmadas em um canal.
        Boolean aprovadaPeloAtendente,

        CanalAprovacao canalAprovacao
) {
    /** Pedido comum, sem aprovação da atendente. */
    public TransacaoRequestDTO(TipoTransacao tipo, BigDecimal valor, String descricao, String contaOrigem, String contaDestino) {
        this(tipo, valor, descricao, contaOrigem, contaDestino, false, null);
    }

    public boolean foiAprovadaPeloAtendente() {
        return Boolean.TRUE.equals(aprovadaPeloAtendente);
    }
}

