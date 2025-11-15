package com.infnet.ex06.model;

import com.infnet.ex06.enums.StatusConsulta;

import java.time.LocalDateTime;
import java.util.UUID;

public class Consulta {

    private final UUID id;
    private final UUID petId;
    private final UUID clienteId;

    private LocalDateTime dataHora;
    private String veterinario;
    private StatusConsulta status;

    public Consulta(UUID id,
                    UUID petId, // referencia com PET
                    UUID clienteId, // referencia com CLIENTE
                    LocalDateTime dataHora,
                    String veterinario) {

        if (petId == null) {
            throw new IllegalArgumentException("PetId é obrigatório.");
        }

        if (clienteId == null) {
            throw new IllegalArgumentException("ClienteId é obrigatório.");
        }

        if (dataHora == null || dataHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Data da consulta não pode ser no passado.");
        }

        if (veterinario == null || veterinario.isBlank()) {
            throw new IllegalArgumentException("Veterinário é obrigatório.");
        }

        this.id = (id != null) ? id : UUID.randomUUID();
        this.petId = petId;
        this.clienteId = clienteId;
        this.dataHora = dataHora;
        this.veterinario = veterinario;
        this.status = StatusConsulta.AGENDADA;
    }

    public void cancelar() {
        if (this.status == StatusConsulta.REALIZADA) {
            throw new IllegalStateException("Não é possível cancelar uma consulta já realizada.");
        }
        this.status = StatusConsulta.CANCELADA;
    }

    public void realizar() {
        if (this.status != StatusConsulta.AGENDADA) {
            throw new IllegalStateException("A consulta deve estar AGENDADA para ser realizada.");
        }
        this.status = StatusConsulta.REALIZADA;
    }

    public UUID getId() {
        return id;
    }

    public UUID getPetId() {
        return petId;
    }

    public UUID getClienteId() {
        return clienteId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getVeterinario() {
        return veterinario;
    }

    public StatusConsulta getStatus() {
        return status;
    }
}
