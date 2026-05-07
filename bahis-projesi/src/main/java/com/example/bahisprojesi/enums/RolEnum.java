package com.example.bahisprojesi.enums;

public enum RolEnum {
    USER("USER"),
    ADMIN("ADMIN");

    private String name;

    private RolEnum(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}