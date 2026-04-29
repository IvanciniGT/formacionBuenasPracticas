package com.curso.diccionarios.ui.consola.impl;

import com.curso.diccionarios.ui.api.DiccionariosUI;
import java.util.Scanner;

public class DiccionariosConsola2UI implements DiccionariosUI {

    private Scanner scanner;

    public DiccionariosConsola2UI() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public String pedirIdioma() {
        // Preguntar en la terminal: Dame el idioma del diccionario a usar (español, inglés, etc.)
        // En tiempo real.. y se toma de ahí:
        System.out.println ("Dame el idioma del diccionario a usar (español, inglés, etc.)");
        // Leer de la terminal
        String idioma = scanner.nextLine();
        return idioma.trim(); // se devuelve el valor que dio el usuario, sin espacios al principio ni al final
    }

}
