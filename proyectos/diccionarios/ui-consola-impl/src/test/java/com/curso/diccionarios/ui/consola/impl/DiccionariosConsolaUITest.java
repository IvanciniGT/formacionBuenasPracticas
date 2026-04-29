package com.curso.diccionarios.ui.consola.impl;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.curso.diccionarios.ui.api.DiccionariosUITest;
import com.curso.diccionarios.ui.api.DiccionariosUI;

class DiccionariosConsolaUITest extends DiccionariosUITest {

    // --- Datos de prueba ---
    private static final String IDIOMA_EXISTENTE      = "Español";
    private static final String IDIOMA_INEXISTENTE     = "Klingon";
    private static final String PALABRA_EXISTENTE      = "melón";
    private static final String PALABRA_INEXISTENTE    = "xkzqwp";

    private static final List<String> SIGNIFICADOS_MELON = List.of(
        "Fruto del melonero, de forma oval o esférica",
        "Persona de escasa inteligencia"
    );

    private final ByteArrayOutputStream salidaConsola = new ByteArrayOutputStream();
    private final PrintStream salidaOriginal = System.out;

    @BeforeEach
    void redirigirSalidaEstandar() {
        System.setOut(new PrintStream(salidaConsola));
    }

    @AfterEach
    void restaurarSalidaEstandar() {
        System.setOut(salidaOriginal);
    }

    @Override
    protected DiccionariosUI obtenerUnaInterfazDiccionariosUI() {
        return new DiccionariosConsolaUI(new String[] {
            obtenerElDiccionarioDePruebasParaUsar(),
            obtenerLaPalabraDePruebasParaUsar()
        });
    }

    // --- Tests concretos de mensajes por consola ---

    @Test
    void mostrarDiccionarioNoEncontradoDebeEscribirMensajeEspecifico() {
        // Given
        DiccionariosUI ui = obtenerUnaInterfazDiccionariosUI();
        // When
        ui.mostrarDiccionarioNoEncontrado(IDIOMA_INEXISTENTE);
        // Then
        assertEquals(String.format(DiccionariosConsolaUIMensajes.DICCIONARIO_NO_ENCONTRADO, IDIOMA_INEXISTENTE), salidaConsola.toString().trim());
    }

    @Test
    void mostrarDiccionarioEncontradoDebeEscribirMensajeEspecifico() {
        // Given
        estableceElDiccionarioDePruebasParaUsar(IDIOMA_EXISTENTE);
        DiccionariosUI ui = obtenerUnaInterfazDiccionariosUI();
        // When
        ui.mostrarDiccionarioEncontrado(IDIOMA_EXISTENTE);
        // Then
        assertEquals(String.format(DiccionariosConsolaUIMensajes.DICCIONARIO_ENCONTRADO, IDIOMA_EXISTENTE), salidaConsola.toString().trim());
    }

    @Test
    void mostrarPalabraNoEncontradaDebeEscribirMensajeEspecifico() {
        // Given
        estableceElDiccionarioDePruebasParaUsar(IDIOMA_EXISTENTE);
        estableceLaPalabraDePruebasParaUsar(PALABRA_INEXISTENTE);
        DiccionariosUI ui = obtenerUnaInterfazDiccionariosUI();
        // When
        ui.mostrarPalabraNoEncontradaEnDiccionario(PALABRA_INEXISTENTE, IDIOMA_EXISTENTE);
        // Then
        assertEquals(String.format(DiccionariosConsolaUIMensajes.PALABRA_NO_ENCONTRADA, PALABRA_INEXISTENTE, IDIOMA_EXISTENTE), salidaConsola.toString().trim());
    }

    @Test
    void mostrarPalabraEncontradaDebeEscribirMensajeEspecifico() {
        // Given
        estableceElDiccionarioDePruebasParaUsar(IDIOMA_EXISTENTE);
        estableceLaPalabraDePruebasParaUsar(PALABRA_EXISTENTE);
        DiccionariosUI ui = obtenerUnaInterfazDiccionariosUI();
        // When
        ui.mostrarPalabraSiEncontradaEnDiccionario(PALABRA_EXISTENTE, IDIOMA_EXISTENTE);
        // Then
        assertEquals(String.format(DiccionariosConsolaUIMensajes.PALABRA_ENCONTRADA, PALABRA_EXISTENTE, IDIOMA_EXISTENTE), salidaConsola.toString().trim());
    }

    @Test
    void mostrarSignificadosDebeEscribirCadaSignificadoEnSuPropiLinea() {
        // Given
        estableceElDiccionarioDePruebasParaUsar(IDIOMA_EXISTENTE);
        estableceLaPalabraDePruebasParaUsar(PALABRA_EXISTENTE);
        DiccionariosUI ui = obtenerUnaInterfazDiccionariosUI();
        // When
        ui.mostrarSignificadosDePalabraSiEncontradaEnDiccionarios(PALABRA_EXISTENTE, IDIOMA_EXISTENTE, SIGNIFICADOS_MELON);
        // Then
        String salida = salidaConsola.toString().trim();
        assertTrue(salida.contains(String.format(DiccionariosConsolaUIMensajes.CABECERA_SIGNIFICADOS, PALABRA_EXISTENTE, IDIOMA_EXISTENTE)));
        SIGNIFICADOS_MELON.forEach(s -> assertTrue(salida.contains(String.format(DiccionariosConsolaUIMensajes.ITEM_SIGNIFICADO, s))));
    }

    // --- Tests camino else: sin argumentos ---

    @Test
    void pedirIdiomaDebeRetornarEmptyCuandoNoSeProporcionaIdioma() {
        // Given - no se establecen args (array vacío)
        DiccionariosUI ui = new DiccionariosConsolaUI(new String[] {});
        // When / Then
        assertTrue(ui.pedirIdioma().isEmpty());
    }

    @Test
    void pedirPalabraDebeRetornarEmptyCuandoNoSeProporcionaPalabra() {
        // Given - solo se pasa el idioma, sin palabra
        DiccionariosUI ui = new DiccionariosConsolaUI(new String[] { IDIOMA_EXISTENTE });
        // When / Then
        assertTrue(ui.pedirPalabra().isEmpty());
    }

}