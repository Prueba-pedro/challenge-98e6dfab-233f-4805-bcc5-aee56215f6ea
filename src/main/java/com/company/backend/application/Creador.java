package com.company.backend.application;

import com.company.backend.domain.ExpertoEnInformacion;

public class Creador {
    public ExpertoEnInformacion crear(String data) {
        return new ExpertoEnInformacion(data);
    }
}