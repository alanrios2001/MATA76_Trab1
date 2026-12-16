package br.ufba.matc76.chamados.dto;

public record ChamadoEntradaDTO(
    String titulo,
    String solicitante,
    String setor,
    String prioridade,
    String status
) {}
