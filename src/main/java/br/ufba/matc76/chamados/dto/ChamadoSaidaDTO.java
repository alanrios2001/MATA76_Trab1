package br.ufba.matc76.chamados.dto;

import br.ufba.matc76.chamados.model.Chamado;

public record ChamadoSaidaDTO(
    Long id,
    String titulo,
    String solicitante,
    String setor,
    String prioridade,
    String status
) {
    public static ChamadoSaidaDTO de(Chamado chamado) {
        return new ChamadoSaidaDTO(chamado.getId(), chamado.getTitulo(), chamado.getSolicitante(),
            chamado.getSetor(), chamado.getPrioridade(), chamado.getStatus());
    }
}
