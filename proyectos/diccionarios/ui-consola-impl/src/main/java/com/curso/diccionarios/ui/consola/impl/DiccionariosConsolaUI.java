package com.curso.diccionarios.ui.consola.impl;

import java.util.List;
import java.util.Optional;
import com.curso.diccionarios.ui.api.DiccionariosUI;

public class DiccionariosConsolaUI implements DiccionariosUI {

    private final String[] args;

    public DiccionariosConsolaUI(String[] args) {
        this.args = args;
    }

    @Override
    public Optional<String> pedirIdioma() {
        return this.args.length > 0 ? Optional.of(this.args[0]) : Optional.empty();
    }

    @Override
    public Optional<String> pedirPalabra() {
        return this.args.length > 1 ? Optional.of(this.args[1]) : Optional.empty();
    }

    @Override
    public void mostrarDiccionarioNoEncontrado(String idioma) {
        System.out.println(String.format(DiccionariosConsolaUIMensajes.DICCIONARIO_NO_ENCONTRADO, idioma));
    }

    @Override
    public void mostrarDiccionarioEncontrado(String idioma) {
        System.out.println(String.format(DiccionariosConsolaUIMensajes.DICCIONARIO_ENCONTRADO, idioma));
    }

    @Override
    public void mostrarPalabraNoEncontradaEnDiccionario(String palabra, String idioma) {
        System.out.println(String.format(DiccionariosConsolaUIMensajes.PALABRA_NO_ENCONTRADA, palabra, idioma));
    }

    @Override
    public void mostrarPalabraSiEncontradaEnDiccionario(String palabra, String idioma) {
        System.out.println(String.format(DiccionariosConsolaUIMensajes.PALABRA_ENCONTRADA, palabra, idioma));
    }

    @Override
    public void mostrarSignificadosDePalabraSiEncontradaEnDiccionarios(String palabra, String idioma, List<String> significados) {
        System.out.println(String.format(DiccionariosConsolaUIMensajes.CABECERA_SIGNIFICADOS, palabra, idioma));
        for (String significado : significados) {
            System.out.println(String.format(DiccionariosConsolaUIMensajes.ITEM_SIGNIFICADO, significado));
        }
    }

}
