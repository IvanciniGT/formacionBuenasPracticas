
# Proyecto: App1 de Diccionarios

Objetivo: Tener un programa, invocable desde linea de comandos, que reciba una palabra y un idioma y me 
devuelva sus significados.

    $ buscarSignificados "melón" "ES"

La palabra melón existe en español y tiene los siguientes significados:
1. Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento.
2. Persona con pocas luces: ERES UN MELON!

    $ buscarSignificados "archilococo" "ES"

La palabra archilococo no existe en español.

    $ buscarSignificados "archilococo" "ELF"

Lo siento, pero no tengo diccionario élfico.

# Qué tipos de tareas, cosas, acciones va a llevar a cabo ese programa? (tareas o acciones conceptuales.. de alto nivel)

- Búsqueda de palabras en un diccionario (si existe un diccionario, si tiene la palabra...)
  - La busqueda es ignoreCASE, o accent insensitive? 
- Interacción con el usuario (Cómo muestra mensajes al usuario... o de donde saca las palabras a buscar... o como recibe el idioma...)
- Cómo/Dónde guardo los diccionarios. 
- Los diccionarios. Cada diccionario será un componente.

Esos componentes de nuestro proyecto, empiezan a presentar alta cohesión... Es decir, dentro de un componente pongo cosas que tienen mucho que ver entre sí.

El objetivo es que esos componentes tengan poco acoplamiento entre sí... es decir, que no dependan mucho unos de otros.

# Módulo 1... ESTO VA A SER UN .jar independiente a todo lo demás.    diccionarios-api.jar
# Tendrá su propio pom.xml
# Tendrá su propio repo de GIT

```java
package com.curso.diccionarios.api;

public interface Diccionario {
    String getIdioma();
    boolean existe(String palabra);
    Optional<List<String>> getSignificados(String palabra);
}

public interface SuministradorDeDiccionarios {
    boolean tienesDiccionarioDe(String idioma);
    Optional<Diccionario> getDiccionario(String idioma);
}
```

Lo que estamos es yendo a una arquitectura de componentes desacoplados != monolítica.

# Módulo 2... ESTO VA A SER UN .jar independiente a todo lo demás.    diccionarios-impl-ficheros.jar
# Tendrá su propio pom.xml
# Tendrá su propio repo de GIT

```java
package com.curso.diccionarios.impl.ficheros;

public class DiccionarioDesdeFichero implements Diccionario {

    public DiccionarioDesdeFichero(String rutaFichero, String idioma) {
        // Aquí se cargaría el diccionario desde el fichero
    }

    public String getIdioma(){
        // Devolver el idioma del diccionario
    }
    public boolean existe(String palabra) {
        // Comprobar si la palabra existe en el diccionario
    }
    public Optional<List<String>> getSignificados(String palabra){
        // Devolver los significados de la palabra, o Optional.empty() si no existe
    }
}

public class SuministradorDeDiccionariosDesdeFicheros implements SuministradorDeDiccionarios {  
    public SuministradorDeDiccionariosDesdeFicheros(String rutaDirectorio) {
        // Aquí se cargarían los diccionarios desde el directorio
    }

    public boolean tienesDiccionarioDe(String idioma) {
        // Comprobar si hay un diccionario para el idioma solicitado
    }

    public Optional<Diccionario> getDiccionario(String idioma) {
        // Devolver el diccionario para el idioma solicitado, o Optional.empty() si no existe
    }
}
```


# Modulo 3: El que procesa una petición de un usuario.    diccionarios-procesador-peticiones.jar

```java
package com.curso.diccionarios.procesador;

import com.curso.diccionarios.api.Diccionario;                      // Esto es una interfaz
import com.curso.diccionarios.api.SuministradorDeDiccionarios;      // Esto es una interfaz
//import com.curso.diccionarios.impl.ficheros.SuministradorDeDiccionariosDesdeFicheros; // Y AQUI EL PROYECTO ESTA MUERTO!

// Acabo de generar ACOPLAMIENTO! Mi ProcesadorDePeticiones esta SOLDADO a una implementación concreta de SuministradorDeDiccionarios.
// si el día de mañana cambia el suministrador de diccionarios, o quiero usar otro, tengo que venir a cambiar esta clase!
// Dicho de otra forma: Tengo que desmontar el motor entero... No es fácilmente mantenible ni facilmente evolucionable.
// Nos acabamos de cargar en potro de los principios SOLID: DIP = Principio de Inversión de Dependencias (Dependency Inversion Principle)
// A nivel de arquitectura nos estamos cagando en otro principio, que también enenció el tio BOB, en el libro CLEAN ARQUITECTURE: Principio del cierre común (Common Closure Principle) .


// Y otros imports que necesite para mostrar mensajes al usuario, o recibir la petición, etc...


public class ProcesadorDePeticiones {

    // Entre otras cosas

    public void procesarPeticion(String palabra, String idioma, SuministradorDeDiccionarios miSuministrador) {
        // Dicho de otra forma, no es mi responsabilidad saber que suministrador de diccionarios se va a usar. Me importa nada...
        // Y por cierto.. que principio básico estamos aplicando aquí? SoC = Separation of Concerns (Separación de preocupaciones)
        //SuministradorDeDiccionarios miSuministrador = new SuministradorDeDiccionariosDesdeFicheros("/ruta/a/los/diccionarios");
        if(miSuministrador.tienesDiccionarioDe(idioma)){
            Optional<Diccionario> potencialDiccionario = miSuministrador.getDiccionario(idioma);
            if(potencialDiccionario.isPresent()){
                Diccionario diccionario = potencialDiccionario.get();
                if(diccionario.existe(palabra)){
                    Optional<List<String>> potencialesSignificados = diccionario.getSignificados(palabra);
                    if(potencialesSignificados.isPresent()){
                        System.out.println("La palabra " + palabra + " existe en el diccionario de " + idioma);
                        System.out.println("y tiene los siguientes significados:");
                        List<String> significados = potencialesSignificados.get();
                        for(int i = 0; i < significados.size(); i++){
                            System.out.println((i+1) + ". " + significados.get(i));
                        }
                    } else {
                        System.out.println("Lo siento, pero tengo problemas al obtener los significados de la palabra " + palabra);
                    }
                } else{
                    System.out.println("La palabra " + palabra + " no existe en el diccionario de " + idioma);
                }
            } else {
                System.out.println("Lo siento, pero tengo problemas al cargar el diccionario de " + idioma);
            }
        } else {
            System.out.println("Lo siento, pero no tengo diccionario de " + idioma);
        }
    }
}
```

# A nivel de clase:

        ProcesadorDePeticiones -> SuministradorDeDiccionariosDesdeFicheros -> DiccionarioDesdeFichero
                               ^^
                            Dependencia (imports, using)


# A nivel de módulos: (ARQUITECTURA DEL SISTEMA)

        diccionarios-procesador-peticiones.jar -> diccionarios-impl-ficheros.jar 
                                               ^^
                                          Dependencia (java, con maven, dentro del pom: <dependency>)

El principio de inversión de la dependencia, se llama asi porque básicamente me invita a darle vuelta a la dependencia: INVERTIR LA FLECHA.
No quiero FLEAS APUNTANDO a una clase (o a un paquete de implementación concreta). De implementaciones SOLO SALEN FLECHAS!

Esto es una cagada, llamada : MONOLITO !

# A nivel de clase:

        ProcesadorDePeticiones -> SuministradorDeDiccionarios <- SuministradorDeDiccionariosDesdeFicheros
                               ^^                             ^^
                                Dependencia (imports, using)


# A nivel de módulos: (ARQUITECTURA DEL SISTEMA)

        diccionarios-procesador-peticiones.jar -> diccionarios-api.jar <- diccionarios-impl-ficheros.jar 
                                               ^^                      ^^
                                          Dependencia (java, con maven, dentro del pom: <dependency>)



Problemas:
1. Anidamiento.. se hace compleja de leer
2. Acoplamiento... estabamos acoplando el ProcesadorDePeticiones a una implementación concreta de SuministradorDeDiccionarios.
3. Cohesión.
4. Me estoy cagando en otro prinpio SOLID: Principio de Responsabilidad Única (Single Responsibility Principle).


```java
public class ProcesadorDePeticiones {

    // Entre otras cosas
    private final UIGraficaDeUsuario uiGraficaDeUsuario;
    private final SuministradorDeDiccionarios miSuministrador;

    public ProcesadorDePeticiones(UIGraficaDeUsuario uiGraficaDeUsuario, SuministradorDeDiccionarios miSuministrador) {  // Aplico un patrón de inyección de dependencias 
                                                                                                                        // Para respetar el principio de inversión de dependencias
                                                                                                                            // Y en paralelo estoy aplicando el principio SoC
        this.uiGraficaDeUsuario = uiGraficaDeUsuario;
        this.miSuministrador = miSuministrador;
    }

    public void procesarPeticion(String palabra, String idioma) {
        // Dicho de otra forma, no es mi responsabilidad saber que suministrador de diccionarios se va a usar. Me importa nada...
        // Y por cierto.. que principio básico estamos aplicando aquí? SoC = Separation of Concerns (Separación de preocupaciones)
        //SuministradorDeDiccionarios miSuministrador = new SuministradorDeDiccionariosDesdeFicheros("/ruta/a/los/diccionarios");
        if(miSuministrador.tienesDiccionarioDe(idioma)){
            Optional<Diccionario> potencialDiccionario = miSuministrador.getDiccionario(idioma);
            if(potencialDiccionario.isPresent()){
                Diccionario diccionario = potencialDiccionario.get();
                this.obtenerSignificadosDeUnaPalabraDeUnDiccionario(diccionario, palabra, idioma);
            } else {
                this.uiGraficaDeUsuario.imprimirMensajeDeProblemaAlCargarDiccionario(idioma);
            }
        } else {
            this.uiGraficaDeUsuario.imprimirMensajeDeDiccionarioNoExistente(idioma);
        }
    }

    public void obtenerSignificadosDeUnaPalabraDeUnDiccionario(Diccionario diccionario, String palabra, String idioma){
        if(diccionario.existe(palabra)){
            Optional<List<String>> potencialesSignificados = diccionario.getSignificados(palabra);
            if(potencialesSignificados.isPresent()){
                this.uiGraficaDeUsuario.imprimirSignificadosDePalabraExistente(palabra, potencialesSignificados.get(), idioma);
            } else {
                this.uiGraficaDeUsuario.imprimirMensajeDeProblemaAlObtenerSignificados(palabra);
            }
        } else{
            this.uiGraficaDeUsuario.imprimirMensajeDePalabraNoExistente(palabra, idioma);
        }
    }
}

public interface UIGraficaDeUsuario {
    void imprimirSignificadosDePalabraExistente(String palabra, List<String> significados, String idioma);
    void imprimirMensajeDeProblemaAlObtenerSignificados(String palabra);
    void imprimirMensajeDePalabraNoExistente(String palabra, String idioma);
    void imprimirMensajeDeProblemaAlCargarDiccionario(String idioma);
    void imprimirMensajeDeDiccionarioNoExistente(String idioma);
}

public class UIGraficaDeUsuarioConsola implements UIGraficaDeUsuario {

    public void imprimirSignificadosDePalabraExistente(String palabra, List<String> significados, String idioma){
        System.out.println("La palabra " + palabra + " existe en el diccionario de " + idioma);
        System.out.println("y tiene los siguientes significados:");
        for(int i = 0; i < significados.size(); i++){
            System.out.println((i+1) + ". " + significados.get(i));
        }
    }

    public void imprimirMensajeDeProblemaAlObtenerSignificados(String palabra){
        System.out.println("Lo siento, pero tengo problemas al obtener los significados de la palabra " + palabra);
    }

    public void imprimirMensajeDePalabraNoExistente(String palabra, String idioma){
        System.out.println("La palabra " + palabra + " no existe en el diccionario de " + idioma);
    }

    public void imprimirMensajeDeProblemaAlCargarDiccionario(String idioma){
        System.out.println("Lo siento, pero tengo problemas al cargar el diccionario de " + idioma);
    }

    public void imprimirMensajeDeDiccionarioNoExistente(String idioma){
        System.out.println("Lo siento, pero no tengo diccionario de " + idioma);
    }
}
```

# Módulo 4: API de interfaz gráfica    diccionarios-ui-api.jar
# Módulo 5: Implementación de interfaz gráfica con Swing    diccionarios-ui-impl-swing.jar
            Implementación de interfaz gráfica a Consola    diccionarios-ui-impl-consola.jar


Búscamos componentes DESACOPLADOS, con alta cohesión. Solid me ayuda a eso.
Quiero poder cambiar la UI son tocar la lógica... y sin tocar donde leches estén persistidos los diccionarios.



Que devuelve esa función? Una lista de strings? MENTIRA
No tengo ni puñetera idea de lo que devuelve.
- Le paso la palabra "melón"... devolverá:
  List.of("Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento.", "Persona con pocas luces: ERES UN MELON!") 
- Si le paso la palabra archilococo?
  - null
    - Puede ser... quizás lo que más sentido tiene, para diferenciar casos.
    - problema .. es ambiguo. No está puesto que sea lo que se va a devolver.
    - Desde JAVA 1.8 está considerado una FATAL mala práctica devolver null. SONARQUBE LO ESCUPE (SMELL CODE DE PRIMERA !)
  - Una lista vacía?
    - Podría ser... pero... estaría devolviendo lo mismo existe o no la palabra. 
  - Exception?
    - Una Exception no se usaría NUNCA JAMAS EN LA VIDA aquí.
    - Las excepciones son para controlar casos EXCEPCIONALES.
    - Que una persona busque una palabra que no exoiste no es excepcional, es algo que va a pasar SIEMPRE
    - Además, una excepcion solo deberia usarse cuando haya algo que pueda invocar que no estoy seguro de si va a funcionar hasta que no lo haya invocado. INTENTAR (TRY) conectar a una BBDD.. pero hasta que no lo intente no se si va a funcionar o no. Puedo intentar abrir un fichero... pero hasta que no lo intente no se si va a funcionar o no.
    - Una Exception es muy cara computacionalmente hablando, lo primero que necesita hacerse es un volcado de la pila de llamadas (stack trace) para saber desde donde se ha invocado esa excepcion, y eso es algo que no quiero que pase cada vez que alguien busque una palabra que no existe.

---


# Componentes / Módulos 

                    (palabras en un fichero)  (palabras en un fichero)
                    diccionario-ES-fichero    diccionario-EN-fichero 
                               v                v
                            Contrato de fichero (esquema XML, JSON, Formato de txt) v1.0.0   
                                    ^
        diccionarios-api <- diccionarios-impl-fichero        diccionarios-ui-api <- diccionarios-ui-impl-consola
                  ^                                            ^
                  |                                            |
                  +------- diccionarios-logica-impl -----------+


                diccionarios-programa-consola.jar (main) -> diccionarios-logica-impl.jar 
                                                            diccionarios-impl-fichero.jar
                                                            diccionarios-ui-impl-consola.jar
                                                            diccionario-ES-fichero.jar
                                                            diccionario-EN-fichero.jar

        Mi programa, que es otro componente depende de IMPLEMENTACIONES (ein?? no habiamos dichero que eso no debíamos? ) A nivel de componente no.
        A nivel de programa CLARO!
        Un programa no se monta con especificaciones... se monta con implementaciones.

> Fabricación de bicicletas:

    Soy DECATLON: BTWIN
        Fabrico yo el sillín? NO
        Fabrico yo el sistema de frenos? NO
        Fabrico yo las ruedas? NO

        ¿Qué pinto en todo esto?
        - Diseño de la bicicleta (arquitectura, componentes, patrones...)
        - Integración de los componentes (montar la bicicleta)

    Para mi sillín... defino una especificación (altura, material, forma...) y busco un (o varios) fabricante que me fabriquen (o tengan) el sillín que cumpla esa especificación.
    Para mi sistema de frenos... defino una especificación (frenos de disco, frenos de tambor, frenos hidráulicos...) y busco un (o varios) fabricante que me fabriquen (o tengan) el sistema de frenos que cumpla esa especificación.
    Para mi ruedas... defino una especificación (tamaño, material, tipo de neumático...) y busco un (o varios) fabricante que me fabriquen (o tengan) las ruedas que cumplan esa especificación.

    Defino una especificación o me adapto a una especificación ya existente, y busco un fabricante que me fabrique el componente que cumpla esa especificación.

    Por ejemplo: 
        Para mis ruedas.. digo.. Quiero unas ruedas: (SPEC_RUEDA_1)
        - de dimatro: 26 pulgadas
        - con neumático de montaña
        - de ancho de llanda de 2.5 pulgadas
        - que sean de material de aluminio

        Esta es mi especificación.
        Igual para mis frenos. 
        Igual para el sillín.

        Luego busco un fabricante que me fabrique o tengan el componente que cumpla esa especificación.

        Hay dependencias entre componentes?
        El sistema de frenos depende de las ruedas? Si pongo ruedas más o menos anchas, puede afectar al sistema de frenos?
            Tengo el SHIMANO DEORE XT M8000, que lo puedo montar sobre ruedas como las que necesito! (SPEC_RUEDA_1)

        Las implementaciones (SHIMANO DEORE XT M8000, SILLIN SELLE ITALIA SLR KIT CARBONIO, RUEDAS MAVIC CROSSMAX XL UST) cumplen mis especificaciones (SPEC_FRENOS_1, SPEC_SILLIN_1, SPEC_RUEDA_1)? Y pueden depender de otras especifiaciones.

        Mi bicileta se monta con especificaciones? No, se monta con implementaciones.


              v1.0.0                                                Implementaciones
            BICICLETA DECATHLON BTWIN Modelo XX32 -> Freno de mano: SHIMANO DEORE XT M8000                  -> SPEC_FRENOS_1 --+
                                                     Sillín:        SILLIN SELLE ITALIA SLR KIT CARBONIO,   -> SPEC_SILLIN_1   |
                                                     Ruedas:        RUEDAS MAVIC CROSSMAX XL UST            -> SPEC_RUEDA_1  <-+

             v1.1.0                                                 Implementaciones
            BICICLETA DECATHLON BTWIN Modelo XX32 -> Freno de mano: SHIMANO DEORE XT M93000                 -> SPEC_FRENOS_1 --+
                                                     Sillín:        SILLIN SELLE ITALIA SLR KIT CARBONIO,   -> SPEC_SILLIN_1   | 
                                                     Ruedas:        RUEDAS MAVIC CROSSMAX XL UST            -> SPEC_RUEDA_1  <-+

---

ESTO ES UNA ESPECIFICACION vvvv
```txt
# Los diccionarios en fichero se deben escribir asi:
palabra=Significado1|Significado2
```

ESTO ES UNA IMPLEMEMTACION DE ESA ESPECIFICACION!
```txt
# Diccionario de Español:
melón=Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento.|Persona con pocas luces: ERES UN MELON!
```

## Esto es sobreingeniería?

Nos estamos pasando? No hay respuesta válida... no estamos en ciencias exactas.
Tendré mis requisitos y mis restricciones. A partir de ahí, decido lo más CONVENIENTE para mi caso concreto.
- Qué personal tengo?
- Qué saben?
- Qué tiempo tengo?
- Habrá muchas modificaciones?
- En qué compónentes?
Solo yo puedo responderme a estar preguntas... Y LA RESPUESTA DIRIGIRÁ TODO MI DESARROLLO. (1)

La principal crítica venía por el coste inicial de montar todo eso.
Esta crítica hoy en día es simplementa RIDICULA. Antes si... hoy?
Si hoy no voy a escribir ni una puñetera linea de código!
- Claude
- Copilot
- ChatGPT
- Github Codex
- etc...

Ya no escribimos código.
Ahora, la arquitectura, los patrones, eso es mio! (VER 1)

# Ejemplos en otros lenguajes
```ts

export interface Diccionario {
    existePalabra(palabra: string): boolean;
    getSignificados(palabra: string): string[] | undefined;
}

```

```csharp

public interface IDiccionario
{
    bool ExistePalabra(string palabra);
    List<string>? GetSignificados(string palabra);
}

```


```java

Dicionario miDiccionario = ;

if(miDiccionario.existePalabra("melón")){
    Optional<List<String>> potencialesSignificados = miDiccionario.getSignificados("melón");
    //if(potencialesSignificados.isPresent()){ // Esto debería de ser innecesario
    //    List<String> significados = potencialesSignificados.get();
    //    // mostrar significados al usuario
    //} else {
        // Hay un bug en el diccionario...
    //}
    List<String> significados = potencialesSignificados.get();
} else{
    // mostrar mensaje de que la palabra no existe
}
```




```java
public class ProcesadorDePeticiones {

    // Entre otras cosas

    public void procesarPeticion(String palabra, String idioma, SuministradorDeDiccionarios miSuministrador ) {
        if(miSuministrador.tienesDiccionarioDe(idioma)){
            Optional<Diccionario> potencialDiccionario = miSuministrador.getDiccionario(idioma);
            if(potencialDiccionario.isPresent()){
                Diccionario diccionario = potencialDiccionario.get();
                if(diccionario.existe(palabra)){
                    Optional<List<String>> potencialesSignificados = diccionario.getSignificados(palabra);
                    if(potencialesSignificados.isPresent()){
                        System.out.println("La palabra " + palabra + " existe en el diccionario de " + idioma);
                        System.out.println("y tiene los siguientes significados:");
                        List<String> significados = potencialesSignificados.get();
                        for(int i = 0; i < significados.size(); i++){
                            System.out.println((i+1) + ". " + significados.get(i));
                        }
                    } else {
                        System.out.println("Lo siento, pero tengo problemas al obtener los significados de la palabra " + palabra);
                    }
                } else{
                    System.out.println("La palabra " + palabra + " no existe en el diccionario de " + idioma);
                }
            } else {
                System.out.println("Lo siento, pero tengo problemas al cargar el diccionario de " + idioma);
            }
        } else {
            System.out.println("Lo siento, pero no tengo diccionario de " + idioma);
        }
    }
}
```
# Prueba unitaria del camino feliz de procesar petición:
- Contexto
  Dado que tengo un suministrador de diccionarios de mentirijillla, que tiene un diccionario de Español.
  Y dado que ese diccionario tiene la palabra "melón" con los siguientes significados: "Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento.", "Persona con pocas luces: ERES UN MELON!"
- Acción
  Cuando llamo a procesarPeticion con la palabra "melón" y el idioma "ES" y ese suministrador de diccionarios de mentirijilla
- Comprobación
  Debe escribir en consola "La palabra melón existe en el diccionario de ES y tiene los siguientes significados: 1. Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento. 2. Persona con pocas luces: ERES UN MELON!" 

```java
// ESTE ES EL BATIDOR sobre el que se apoya mi prueba unitaria. En este caso es un STUB, porque es un componente de mentira PREFIJADOS. HARDOCEADOS. que devuelve datos de mentira, pero que me sirve para probar el camino feliz de mi procesador de peticiones.
public class SuministradorDeDiccionariosDeMentirijilla implements SuministradorDeDiccionarios {

    public boolean tienesDiccionarioDe(String idioma) {
        return "ES".equals(idioma);
    }

    public Optional<Diccionario> getDiccionario(String idioma) {
        if("ES".equals(idioma)){
            return Optional.of(new DiccionarioDeMentirijilla());
        } else {
            return Optional.empty();
        }
    }
    private class DiccionarioDeMentirijilla implements Diccionario {
        public String getIdioma() {
            return "ES";
        }

        public boolean existe(String palabra) {
            return "melón".equals(palabra);
        }

        public Optional<List<String>> getSignificados(String palabra) {
            if("melón".equals(palabra)){
                return Optional.of(List.of("Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento.", "Persona con pocas luces: ERES UN MELON!"));
            } else {
                return Optional.empty();
            }
        }
    }
}
```


# Prueba unitaria del camino de no hay diccionario de procesar petición:
- Contexto
  Dado que tengo un suministrador de diccionarios de mentirijillla, que no tiene diccionario élfico.
- Acción
  Cuando llamo a procesarPeticion con la palabra "melón" y el idioma "ELF" y ese suministrador de diccionarios de mentirijilla
- Comprobación
  Debe escribir en consola "Lo siento, pero no tengo diccionario de ELF" 

```java
public class SuministradorDeDiccionariosDeMentirijilla implements SuministradorDeDiccionarios {

    public boolean tienesDiccionarioDe(String idioma) {
        return false;
    }

    public Optional<Diccionario> getDiccionario(String idioma) {
        return Optional.empty();
    }
}
```

Todas estas clases de prueba hay que montarlas.
Vamos a romper un mito.. o confirmarlo.
Si tengo un fichero con 100 líneas de código, para probarlo fácil, neceito al menos 1000 líneas de código.
El volumen de código de pruebas es entorno a un orden de magnitud superior al volumen de código de producción.

ESTA ES LA REALIDAD.

Y ahora viene la crítica: NO HAY PASTA! NO HAY TIEMPO! NO HAY PERSONAL! NO HAY NADA! NO PUEDO HACER TODO ESO!

Respuesta :
- Antes: Culpa tuya por no haberlo presupuestado... para la próxima ya sabes!
- Ahora: Da igual.. con 20 minutos y cualquier IA te montas todas las pruebas y más!

En paralelo deciros que esas clases de mentirijilla REALMENTE NO LAS CREAMOS NOSOTROS. 
Hay que crearlas... pero lo delegamos a librerias, como Mockito, que nos crean esas clases de mentirijilla por nosotros, y nos permiten configurar su comportamiento de forma muy sencilla.

```java

@Mock // Crea tu una clase que yo pueda posteriormente parametrizar en base a esta interfaz que te doy
private SuministradorDeDiccionarios miSuministrador;
@Mock // Crea tu una clase que yo pueda posteriormente parametrizar en base a esta interfaz que te doy
private Diccionario diccionarioDeMentirijilla;

@Test
public void probarCaminoFelizDeProcesarPalabra(){
    // Configuro el comportamiento de mi suministrador de diccionarios de mentirijilla, para que se comporte como yo quiero en este test concreto.
    Mockito.when(miSuministrador.tienesDiccionarioDe("ES")).thenReturn(true);
    Mockito.when(diccionarioDeMentirijilla.existe("melón")).thenReturn(true);
    Mockito.when(diccionarioDeMentirijilla.getSignificados("melón")).thenReturn(Optional.of(List.of("Fruto de la planta del melón, de forma esférica u ovalada, con una piel gruesa y rugosa, y una pulpa jugosa y dulce, que se consume como alimento.", "Persona con pocas luces: ERES UN MELON!")));
    Mockito.when(miSuministrador.getDiccionario("ES")).thenReturn(Optional.of(diccionarioDeMentirijilla));

    // Aquí iría el código para capturar la salida por consola, para luego poder comprobarla.

    ProcesadorDePeticiones procesadorDePeticiones = new ProcesadorDePeticiones();
    procesadorDePeticiones.procesarPeticion("melón", "ES", miSuministrador);

    // Aquí iría el código para comprobar que la salida por consola es la esperada.
}

@ Test
public void probarCaminoDeNoHayDiccionario(){
    // Configuro el comportamiento de mi suministrador de diccionarios de mentirijilla, para que se comporte como yo quiero en este test concreto.
    Mockito.when(miSuministrador.tienesDiccionarioDe("ELF")).thenReturn(false);
    Mockito.when(miSuministrador.getDiccionario("ELF")).thenReturn(Optional.empty());

    // Aquí iría el código para capturar la salida por consola, para luego poder comprobarla.
}

@Test
public void probarCaminoDeNoExisteLaPalabra(){
    // Configuro el comportamiento de mi suministrador de diccionarios de mentirijilla, para que se comporte como yo quiero en este test concreto.
    Mockito.when(miSuministrador.tienesDiccionarioDe("ES")).thenReturn(true);
    Mockito.when(diccionarioDeMentirijilla.existe("archilococo")).thenReturn(false);
    Mockito.when(miSuministrador.getDiccionario("ES")).thenReturn(Optional.of(diccionarioDeMentirijilla));

    // Aquí iría el código para capturar la salida por consola, para luego poder comprobarla.
}
```

Mockito es una librería de JAVA... pero hay 500 en todos los lenguajes de programación, que hacen exactamente lo mismo.
- .net c# -> Moq
- js      -> Jest, Sinon.JS
- python  -> unittest.mock
- etc...


## Top-Down
Lo que queremos es un sistema que por consola se le pasen argumentos: Palabra e idioma, y nos devuelva:
- los significados de esa palabra en ese idioma.
- un mensaje de error si no hay diccionario de ese idioma
- un mensaje de error si no existe la palabra en ese idioma

### Puedo empezar por la interacción con la UI (API-UI)

#### diccionarios-ui-api.jar

Vamos a aplicar una de las mejores prácticas que tenemos hoy en día en desarrollo de software. Definir las pruebas! Aplicamos TDD


        diccionarios-ui-api <- diccionarios-ui-consola-impl