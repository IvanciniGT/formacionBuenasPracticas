package com.curso.diccionarios.ui.api;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public abstract class DiccionariosUITest {

    private String diccionarioDePruebasAUsar;
    private String palabraDePruebasAUsar;

    protected abstract DiccionariosUI obtenerUnaInterfazDiccionariosUI();

    protected void estableceElDiccionarioDePruebasParaUsar(String diccionarioDePruebasAUsar) {
        this.diccionarioDePruebasAUsar = diccionarioDePruebasAUsar;
    }
    public String obtenerElDiccionarioDePruebasParaUsar() {
        return this.diccionarioDePruebasAUsar;
    }

    protected void estableceLaPalabraDePruebasParaUsar(String palabraDePruebasAUsar) {
        this.palabraDePruebasAUsar = palabraDePruebasAUsar;
    }
    public String obtenerLaPalabraDePruebasParaUsar() {
        return this.palabraDePruebasAUsar;
    }


    @Test
    void probarQueSoyCapazDeTenerUnaInterfazDeUsuario() {
        // Given - Contexto
        // When  - Acción
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // Then - Resultado esperado
        assertNotNull(diccionariosUI);
    }

    @Test
    void probarQuePuedoPedirElIdiomaAUsar() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Español");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // When  - Acción
        Optional<String> idioma = diccionariosUI.pedirIdioma();
        // Then - Resultado esperado
        assertTrue(idioma.isPresent());
        assertEquals(obtenerElDiccionarioDePruebasParaUsar(), idioma.get());
    }

    @Test
    void probarQuePuedoPedirLaPalabraABuscar() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Español");
        this.estableceLaPalabraDePruebasParaUsar("melón");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // When  - Acción
        Optional<String> palabra = diccionariosUI.pedirPalabra();
        // Then - Resultado esperado
        assertTrue(palabra.isPresent());
        assertEquals(obtenerLaPalabraDePruebasParaUsar(), palabra.get());
    }

    @Test
    void probarQuePuedoMostrarQueElDiccionarioNoFueEncontrado() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Klingon");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // When / Then - No debe lanzar ninguna excepción
        assertDoesNotThrow(() -> diccionariosUI.mostrarDiccionarioNoEncontrado("Klingon"));
    }

    @Test
    void probarQuePuedoMostrarQueElDiccionarioFueEncontrado() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Español");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // When / Then - No debe lanzar ninguna excepción
        assertDoesNotThrow(() -> diccionariosUI.mostrarDiccionarioEncontrado("Español"));
    }

    @Test
    void probarQuePuedoMostrarQueLaPalabraNoFueEncontradaEnElDiccionario() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Español");
        this.estableceLaPalabraDePruebasParaUsar("xkzqwp");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // When / Then - No debe lanzar ninguna excepción
        assertDoesNotThrow(() -> diccionariosUI.mostrarPalabraNoEncontradaEnDiccionario("xkzqwp", "Español"));
    }

    @Test
    void probarQuePuedoMostrarQueLaPalabraSiFueEncontradaEnElDiccionario() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Español");
        this.estableceLaPalabraDePruebasParaUsar("melón");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        // When / Then - No debe lanzar ninguna excepción
        assertDoesNotThrow(() -> diccionariosUI.mostrarPalabraSiEncontradaEnDiccionario("melón", "Español"));
    }

    @Test
    void probarQuePuedoMostrarLosSignificadosDeLaPalabraEncontradaEnElDiccionario() {
        // Given - Contexto
        this.estableceElDiccionarioDePruebasParaUsar("Español");
        this.estableceLaPalabraDePruebasParaUsar("melón");
        DiccionariosUI diccionariosUI = this.obtenerUnaInterfazDiccionariosUI();
        List<String> significados = List.of(
            "Fruto del melonero, de forma oval o esférica",
            "Persona de escasa inteligencia"
        );
        // When / Then - No debe lanzar ninguna excepción
        assertDoesNotThrow(() -> diccionariosUI.mostrarSignificadosDePalabraSiEncontradaEnDiccionarios("melón", "Español", significados));
    }

}