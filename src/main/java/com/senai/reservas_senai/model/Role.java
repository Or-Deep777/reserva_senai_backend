package com.senai.reservas_senai.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum Role {

    ADMIN,
    PROFESSOR;

    @JsonCreator
    public static Role from(String value) {
        return Role.valueOf(value.toUpperCase());
    }
}