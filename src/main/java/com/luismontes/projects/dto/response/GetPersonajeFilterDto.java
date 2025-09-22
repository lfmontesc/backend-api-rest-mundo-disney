package com.luismontes.projects.dto.response;

import java.io.Serializable;

public record GetPersonajeFilterDto(
        String imagen,
        String nombre
) implements Serializable {}
