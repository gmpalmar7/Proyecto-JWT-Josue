package org.generation.dto;

public record AuthRequest(String email, String password) {
}

//el record ahorra muchas lineas de codigo de si lo hubieramos escrito directo como clase.
//y solo aplica a metodos inmutables. No hace setters