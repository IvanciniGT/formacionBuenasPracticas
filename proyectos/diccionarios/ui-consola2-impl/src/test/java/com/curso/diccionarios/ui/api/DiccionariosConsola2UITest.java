package com.curso.diccionarios.ui.consola.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.curso.diccionarios.ui.api.DiccionariosUITest;
import com.curso.diccionarios.ui.api.DiccionariosUI;

import java.io.ByteArrayInputStream;

public class DiccionariosConsola2UITest extends DiccionariosUITest {

    @Override
    protected DiccionariosUI obtenerUnaInterfazDiccionariosUI() {
        return new DiccionariosConsola2UI( );
    }

    protected void  estableceElDiccionarioDePruebasParaUsar(String diccionarioDePruebasAUsar) {
        // Pero lo que hago es escribir este valor en el canal de entrada de la terminal, para que el programa lo lea y lo tome como valor del idioma a usar
        System.setIn(new ByteArrayInputStream((diccionarioDePruebasAUsar + "\n").getBytes()));

        super.estableceElDiccionarioDePruebasParaUsar(diccionarioDePruebasAUsar);
    }


}