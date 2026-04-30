package com.curso.diccionarios.ui.api;

import java.util.List;
import java.util.Optional;

public interface DiccionariosUI {

    Optional<String> pedirIdioma();
    Optional<String> pedirPalabra();

    //////

    void mostrarDiccionarioNoEncontrado(String idioma);
    void mostrarDiccionarioEncontrado(String idioma);

    void mostrarPalabraNoEncontradaEnDiccionario(String palabra, String idioma);
    void mostrarPalabraSiEncontradaEnDiccionario(String palabra, String idioma);
    void mostrarSignificadosDePalabraSiEncontradaEnDiccionarios(String palabra, String idioma, List<String> significados);

}
// Este archivo/Componente del sistema tiene cierta cohesión en sus funciones... Todas hablan de temas de UI y comunicación con usuario.
// Pero... hay 2 grupos claros y muy diferenciados.
// Datos de entrada (pedirIdioma, pedirPalabra)
// Y datos de salida (mostrarDiccionarioNoEncontrado, mostrarDiccionarioEncontrado, mostrarPalabraNoEncontradaEnDiccionario, mostrarPalabraSiEncontradaEnDiccionario, mostrarSignificadosDePalabraSiEncontradaEnDiccionarios).

// Si lo separo, genero 2 componentes con mayor cohesión entre si.
// es más... la forma en la que pido los datos no tiene nada que ver con la forma en la que muestro los datos.
// Esas funciones resulta que no presentaban tanta cohexión entre si.. como me parecía a priori!

// Puede parecer una gilipollez... pero...
// V1. Donde me pedían que los siognificados los saque por pantalla
// V2. Donde me pueden pedir que los significados salgan por pantalla o:
// - Me lleguen por email
// - Me genere un PDF

// Y ahora qué?
// buscarSignificados ES melón --output pdf
// buscarSignificados ES melón --output email --email.address=ivan@yo.com
// buscarSignificados ES melón --output console (default)


// Evidentemente, puedo hacer que este programa sepa hacer todo eso... RUINA EN MANTENIMIENTO
// Debería separar lo que es captura de datos y lo que es presentación de datos.
// Eso es lo que me diría el principio Open/Closed. El programa debería estar abierto a extensión pero cerrado a modificación
// Es decir, si ya tengo algo hecho, no deberia de tocarlo.
// Extenendelo AÑADIENDO lo que quieras.
