package com.infnet.ex07.service;

import com.infnet.ex06.model.Consulta;
import com.infnet.ex07.spi.ConsultaRepository;
import com.infnet.ex07.spi.DomainEventPublisher;
import com.infnet.ex07.events.ConsultaAgendadaEvent;

import java.time.LocalDateTime;
import java.util.UUID;

public class AgendamentoService {

    private final ConsultaRepository consultaRepository;
    private final DomainEventPublisher eventPublisher;

    public AgendamentoService(ConsultaRepository consultaRepository,
                              DomainEventPublisher eventPublisher) {
        this.consultaRepository = consultaRepository;
        this.eventPublisher = eventPublisher;
    }

    public Consulta agendarConsulta(UUID petId,
                                    UUID clienteId,
                                    LocalDateTime dataHora,
                                    String veterinario) {

        Consulta consulta = new Consulta(
                UUID.randomUUID(),
                petId,
                clienteId,
                dataHora,
                veterinario
        );

        consultaRepository.save(consulta);

        ConsultaAgendadaEvent event = new ConsultaAgendadaEvent(
                UUID.randomUUID(),
                consulta.getId(),
                consulta.getPetId(),
                consulta.getClienteId(),
                consulta.getDataHora(),
                consulta.getVeterinario(),
                consulta.getStatus()
        );

        eventPublisher.publish(event);

        return consulta;
    }
}
