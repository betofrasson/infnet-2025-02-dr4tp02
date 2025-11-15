package com.infnet.ex07.spi;

import com.infnet.ex06.model.Consulta;

public interface ConsultaRepository {
    void save(Consulta consulta);
    Consulta findById(String id);
}
