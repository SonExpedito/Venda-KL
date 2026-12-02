package com.goti.venda.dto;

import java.io.Serializable;

public class VendaDTOs {

    // Enviado pelo cliente via POST
    public static class RequisicaoCompraDTO {
        private String liveId;
        private String usuarioId;
        private Integer quantidade;

        public RequisicaoCompraDTO() {}

        public RequisicaoCompraDTO(String liveId, String usuarioId, Integer quantidade) {
            this.liveId = liveId;
            this.usuarioId = usuarioId;
            this.quantidade = quantidade;
        }

        public String liveId() { return liveId; }
        public String usuarioId() { return usuarioId; }
        public Integer quantidade() { return quantidade; }

        public String getLiveId() { return liveId; }
        public void setLiveId(String liveId) { this.liveId = liveId; }
        public String getUsuarioId() { return usuarioId; }
        public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }
        public Integer getQuantidade() { return quantidade; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    }

    // Mensagem enviada para a fila de solicitação
    public static class MensagemSolicitacaoDTO implements Serializable {
        private String protocolo;
        private String liveId;
        private Integer quantidade;

        public MensagemSolicitacaoDTO() {}

        public MensagemSolicitacaoDTO(String protocolo, String liveId, Integer quantidade) {
            this.protocolo = protocolo;
            this.liveId = liveId;
            this.quantidade = quantidade;
        }

        public String protocolo() { return protocolo; }
        public String liveId() { return liveId; }
        public Integer quantidade() { return quantidade; }

        public String getProtocolo() { return protocolo; }
        public void setProtocolo(String protocolo) { this.protocolo = protocolo; }
        public String getLiveId() { return liveId; }
        public void setLiveId(String liveId) { this.liveId = liveId; }
        public Integer getQuantidade() { return quantidade; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    }

    // Mensagem recebida da fila de resposta do produto
    public static class MensagemRespostaDTO implements Serializable {
        private String protocolo;
        private boolean aprovado;
        private String motivo;

        public MensagemRespostaDTO() {}

        public MensagemRespostaDTO(String protocolo, boolean aprovado, String motivo) {
            this.protocolo = protocolo;
            this.aprovado = aprovado;
            this.motivo = motivo;
        }

        public String protocolo() { return protocolo; }
        public boolean aprovado() { return aprovado; }
        public String motivo() { return motivo; }

        public String getProtocolo() { return protocolo; }
        public void setProtocolo(String protocolo) { this.protocolo = protocolo; }
        public boolean isAprovado() { return aprovado; }
        public void setAprovado(boolean aprovado) { this.aprovado = aprovado; }
        public String getMotivo() { return motivo; }
        public void setMotivo(String motivo) { this.motivo = motivo; }
    }
}
