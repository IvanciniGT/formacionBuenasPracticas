package com.curso.diccionarios.ui.api;

import java.util.List;
import java.util.Optional;

public interface DiccionariosUI {

    Optional<String> pedirIdioma();
    Optional<String> pedirPalabra();

    void mostrarDiccionarioNoEncontrado(String idioma);
    void mostrarDiccionarioEncontrado(String idioma);

    void mostrarPalabraNoEncontradaEnDiccionario(String palabra, String idioma);
    void mostrarPalabraSiEncontradaEnDiccionario(String palabra, String idioma);
    void mostrarSignificadosDePalabraSiEncontradaEnDiccionarios(String palabra, String idioma, List<String> significados);

}
