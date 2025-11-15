package com.infnet.ex10.events;

import com.infnet.ex06.enums.StatusConsulta;
import com.infnet.ex09.events.DomainEvent;

import java.time.LocalDateTime;
import java.util.UUID;

public class ConsultaAgendadaEvent extends DomainEvent {

    private final UUID consultaId;
    private final UUID petId;
    private final UUID clienteId;
    private final LocalDateTime dataHora;
    private final String veterinario;
    private final StatusConsulta status;

    public ConsultaAgendadaEvent(UUID consultaId, UUID petId, UUID clienteId, LocalDateTime dataHora, String veterinario, StatusConsulta status) {
        super("ConsultaAgendada");
        this.consultaId = consultaId;
        this.petId = petId;
        this.clienteId = clienteId;
        this.dataHora = dataHora;
        this.veterinario = veterinario;
        this.status = status;
    }

    public UUID getConsultaId() {
        return consultaId;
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
