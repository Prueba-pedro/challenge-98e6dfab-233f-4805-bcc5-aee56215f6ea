package com.company.backend.application;

import com.company.backend.application.Creador;

public class Controlador {
    private Creador creador;

    public Controlador(Creador creador) {
        this.creador = creador;
    }

    public void ejecutar() {
        ExpertoEnInformacion info = creador.crear("data");
        // Lógica de control y coordinación
    }
}