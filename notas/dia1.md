
# Buenas prácticas para desarrolladores

"Un producto de software, es por definición, un producto sujeto a cambios y mantenimiento"

Que un programa funcione es lo de menos.. se da por descontado.
Si no funciona, no es un programa... es un txt con pretensiones.


    Escribir código <> Pruebas -> OK -> Refactorización <> Pruebas -> OK -> Liberar el producto
    ----- 50% del trabajo -----         ------- 50% del trabajo -----
            20 horas                            20 horas

## Deuda técnica

Esto tiene que ver con €€€ y Horas de trabajo... Y además la deuda técnica, como toda deuda, genera intereses... cuanto más tarde en pagar, mayores son.

Sonar me puede decir que una variable la tengo mal nombrada:

```java
int c = 0;
```

Puede tasar el arreglo de eso (el ponerle un nombre más decente en 10-20 minutos).
- Cuánto me costaría a mi HOY, que estoy escribiendo el código, poner un nombre más decente? 10 segundos.
- Cuánto me costaría a mi MAÑANA, que ya tengo el código escrito, poner un nombre más decente? 1 minuto.
- Cuánto una persona nueva en el proyecto, que ni lo tiene en su máquina (clonar el repo), configurar entorno.. leer el código, entenderlo, y luego cambiar el nombre de la variable? 20 minutos.

Hay un concepto que en otras industrias se usa mucho..,. y en el software se ha usado poco.. cada vez se usa más por suerte: LCC (Life Cycle Cost) o Costo del ciclo de vida... es decir, cuánto me cuesta a mi mantener el código a lo largo de su vida útil... y esto tiene que ver con la deuda técnica... cuanto más deuda técnica, mayor es el LCC.

- El costo del desarollo inicial de un sistema es ínfimo comoparado con el LCC. Ese LCC incluirá:
  - Operación del sistema.
  - Evolutivos... aquí se puede ir de madre un proyecto.
  - Si el código no es fácil de evolucionar, el costo de los evolutivos se dispara... y esto es lo que pasa con la deuda técnica.

# Las buenas prácticas tienen como finalidad escribir un código que sea fácil de evolucionar y mantener.

Pregunta. Cuándo nos dimos cuenta de esto? A finales de los 60 se produce la GRAN CRISIS DEL SOFTWARE!

Ahí se cayó el chiringuito.... llevábamos unas 2 décadas creando código. Había muchísimo código escrito... por cada persona a su bola!
No había estandarización, método, ni nada... y el software se volvió inmantenible... y se empezó a hablar de la crisis del software.
Esto dió lugar a la ingeniería del software.
Se sentaron las bases :
- Conceptos clave: modularidad, abstracción, encapsulamiento, cohesión, acoplamiento, etc.
- Patrones de diseño.
- Metodologías de desarrollo : Waterfall, V-Model, Espiral...

Caímos en un error... Aunque hubo muchas cosas buenas... Pero caímos en un error:
- Hipercontrol
- Burocracia
- Documentación excesiva
- Procesos rígidos
- Enfoque en la planificación y no en la ejecución

# Principios en el mundo del software

en el mundo de las ciencias exactas, la palabra principio es sinónimo de ley... es algo que se cumple siempre. Eso pasa en física, quñimica, matemáticas, incluso en ciencias de la computación.

En ingeniería de software, el término principio tiene otro significado.. similar al que tiene en las ciencias inexactas, ciencias sociales...

En el mundo del software hay muchos principios. Son conceptos, ideas, que si las respeto me garantizan cosas.
La mayor parte de los principios en el mundo del software, lo que me garantizan es que si los respeto, mi código va a ser fácil de mantener y evolucionar... es decir, que va a ser un código de calidad.

## Principio SoC (Separation of Concerns) o Separación de preocupaciones.

La mayor parte de la gente piensa que este principio se refiere a la separación de capas... que un paquete, módulo o clase, debe tener una única responsabilidad o hacer un tipo de trabajo concreto. Y NI PARECIDO.

Ese es un concepto que tiene otro nombre: COHESIÓN. 

Este prioncipio habla de la capacidad del cerebro humano. Lo enunció uno de los grandes programadores de la historia: Edsger Dijkstra, en 1974.
En lo que posteriormente se publicó como un paper: THE HUMBLE PROGRAMMER. Realmente el contenido de ese paper fue el discurso que dió cuando recibió el premio Turing en 1972.

Hablaba de las limitaciones del cerebro humano.. y de cómo cuando hacemos una tarea, deberiamos concentrarnos solo en esa tarea, ignorando todo lo demás... Simplemente por humildad, entendiendo las limitaciones de nuestro cerebro.

Está bien tener un overview de un sistema... Incluso puedo trabajar a ese nivel.. pero entonces no entro en detalles.
Cuando ya quiero entrar en detalles de un componente concreto, tengo que centrarme solo en ese componente... y no pensar en nada más... ni siquiera en el resto del sistema... porque si no, mi cerebro se va a saturar... y no va a ser capaz de procesar toda esa información... y entonces voy a cometer errores... y esos errores van a ser difíciles de detectar... y por ende, difíciles de corregir.

# COHESIÓN Y ACOPLAMIENTO

Eso sale a principios de los 70... junto con el concepto de ACOPLAMIENTO... cuando se empiezxa a hablar de PROGRAMACIÓN ESTRUCTURADA... y se empieza a hablar de la importancia de escribir código modular... y ahí se acuñan los conceptos de cohesión y acoplamiento.

COHESION ES EL GRADO EN EL QUE LOS ELEMENTOS DE UN MÓDULO, CLASE, PAQUETE, etc. ESTÁN RELACIONADOS ENTRE SÍ.
ACOPLAMIENTO ES EL GRADO EN EL QUE UN MÓDULO, CLASE, PAQUETE, etc. DEPENDE DE OTROS MÓDULOS, CLASES, PAQUETES, etc.

Cohesión es una medida de fuerza de un módulo / clase... que indica cómo de fuertes son las relaciones entre los elementos que lo componen... y cuanto más fuerte es esa relación, mayor es la cohesión... y cuanto mayor es la cohesión, mejor es el diseño del módulo / clase.

Acoplamiento es una medida de dependencia entre módulos / clases... que indica cómo de dependiente es un módulo / clase de otros módulos / clases... y cuanto más dependiente es, mayor es el acoplamiento... y cuanto mayor es el acoplamiento, peor es el diseño del módulo / clase.

El objetivo base es escribir código con alta cohesión y bajo acoplamiento.

---

> Proyecto: App1 de Diccionarios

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

> Pregunta. Cuántos proyectos/módulos/repositorios de git, archivos pom.xml monto para esta app 1.
- 1                         XX
- 2                         X     (comunicación usuario / repositorio diccionarios)
- 1 por cada diccionario    X     (diccionario español, diccionario inglés, diccionario francés, etc.)

Mi respuesta:
- 1 ... ni de coña... 1 repo = MONILITO = ALTO ACOPLAMIENTO y BAJA COHESION... mal asunto...
  Cuando a este coche haya que cambiarle al aceite... flipas!
- 2... no está mal... al menos separar esos conceptos.. pero... De entra siempre que hay 2... tiene que haber 3 (API DE COMUNICACION ENTRE ELLOS)... y me temo que claramente hay más concepto hay dentro.
- 1 por cada diccionario... Eso por descontado! Pero aquí hay otro concepto:
  - Una cosa es el programa
  - Otra cosa son los datos con los que opera el programa... que hay que crearlos... y tenrdrán su versión

Tengo la V1.0.0 del programa de diccionarios.
- Ahora mismo tiene cargada la v1.0.0 del diccionario de Español.
- Mañana quiero cargar la v1.0.0 del diccionario de Inglés.
- Y pasado mañana quiero cargar la v1.1.0 del diccionario de Español.

Quiero tener la necesidad de redesplegar el programa para ello? NO.. pero si está todo junto en un repo...
Como controlo si quiera que el diccionario ha subido de versión sin que el programa haya subido de versión.
Cada diccionario debe llevar su cliclo de vida , independiente (en la medida de lo posible) de la del programa... y eso implica que cada diccionario debe estar en un repo independiente.

---

# Versionado de software.

Habitualmente usamos lo que se llama esquema de versionado semántico... que es un esquema de versionado que se basa en 3 números separados por puntos: MAJOR.MINOR.PATCH

vA.B.C

                ¿Cuándo suben?
    A = MAJOR   Breaking change. Cambios incompatibles con versiones anteriores. 
                Básicamente cuando quito algo del API (funcionalidad) con o sin reemplazo!
    B = MINOR   Nueva funcionalidad
                Funcionalidad marcada como obsoleta (deprecated)
                + Opcionalmente pueden venir arreglos de bugs (bugfixes)
    C = PATCH   Arreglo de bugs (Bugfixes). Cuando quito DEFECTOS en mi producto.

    Tenía la v1.0.0 del diccionario de Español.
    Y he subido a la v1.0.1... que significa eso? He arreglado un bug... el programa no se ha roto... no he añadido nada nuevo... simplemente he arreglado un bug.
    Y he subido a la v1.1.0... que significa eso? Añadir palabras o algunas palabras marcarlas como que están en desuso (deprecated)... pero ahí siguen.
    Incluso desapecer palabras, en este caso entraría como MINOR. No es un breaking change... porque el programa sigue funcionando con esta versión del diccionario. Y lo puedo seguir usando igual que lo estaba usando.
    Quizás he arreglado alguna errata.
    Y la v2.0.0 que sería? Esto sería más que el diccionario v1 trabajaba en formato JSON y el v2 trabaja en formato XML... eso es un cambio incompatible con versiones anteriores...Si mi programa esperaba recibir diccionarios JSON, ahora con el cambio a XML, el programa se rompe... y eso es un breaking change... y por lo tanto, subo la versión MAJOR.

    Programa de diccionarios v1.0.0
    Programa de diccionarios v1.0.1 -> Puede arreglar fallos en la UI, o mejoras de rendimiento.
    Programa de diccionarios v1.1.0 -> Puede añadir nuevas funcionalidades, como por ejemplo, la posibilidad de buscar sin acentos, o que si el diccionario trae ejemplos, que los muestre también.
    Programa de diccionarios v2.0.0 -> Puede cambiar el formato de los diccionarios. Antes aceptaba JSON y ahora solo acepta XML. Eso es un cambio incompatible con versiones anteriores... y por lo tanto, subo la versión MAJOR.

    Este concepto es clave. EL CONCEPTO DE VERSION.. y de control de cambios, especialmente en el mundo del software, donde los cambios vendrán de continuo.

    Y es lo primero que casi nunca tenemos claro... y que en general usamos poco...

---

# Principios SOLID de desarrollo de software

Aquí tenemos al tio BOB (Robert Cecil Martin), uno de los grandes programadores de la historia, que en 2002 publicó "Clean Code", donde enunciaba 5 principios fundamentales para que un sistema fuese fácil de mantener y evolucionar... y esos principios son los principios SOLID.

S - Single Responsibility Principle (SRP) o Principio de responsabilidad única.
O - Open/Closed Principle (OCP) o Principio de abierto/cerrado.
L - Liskov Substitution Principle (LSP) o Principio de sustitución de Liskov.
I - Interface Segregation Principle (ISP) o Principio de segregación de interfaces.
D - Dependency Inversion Principle (DIP) o Principio de inversión de dependencia

---

# L - Liskov Substitution Principle (LSP) o Principio de sustitución de Liskov.

Este principio lo enunció Barbara Liskov, otra de las grandes programadoras de la historia, en 1987, en un paper titulado "Data Abstraction and Hierarchy", aunque el principio se hizo popular gracias a Robert C. Martin, que lo incluyó en su libro "Clean Code".

Lo que dice es: "Si S es un subtipo de T, entonces los objetos de tipo T pueden ser reemplazados por objetos de tipo S sin alterar las propiedades/comportamiento deseables del programa"

El problema no es a nivel de implementación... sino como de fuerte blindo el contrato que define el TIPO de dato que sea.

# D - Dependency Inversion Principle (DIP) o Principio de inversión de dependencia

Dice: Una implementación de un componente de alto nivel, no debe depender de una implementación de un componente de bajo nivel. Ambos deben depender solamente de abstracciones. 
Y las abstracciones no deben depender de los detalles, sino que los detalles deben depender de las abstracciones.

# S - Single Responsibility Principle (SRP) o Principio de responsabilidad única.

Este principio es de los peor entendidos de SOLID. 
El concepto es complejo.. y el tio Bob no ayudó.
Al tío BOB le costó 3 definiciones diferentes hasta que dio con la definitiva... y aún así, es difícil de entender.
  
  La primera definición, decía: "Una clase debe atender a una única responsabilidad". 
    PROBLEMA: Qué se entiende por responsabilidad? Es un concepto ambiguo... y cada uno lo puede interpretar de una forma diferente.
    Básicamente se entindía como que una clase hiciera solo una cosa.
    Pero esto es un sentido. Una función es la que debe hacer solo una cosa... una clase puede tener varias funciones... y por lo tanto, puede hacer varias cosas...
    Además...que una clase haga cosas de la misma naturaleza está ya establedcido. por el concepto de COHESIÓN.
  
  La segunda defición, decía: "Una clase debe tener una única razón para cambiar". 
    PROBLEMA: Qué se entiende por razón para cambiar? Es un concepto ambiguo... y cada uno lo puede interpretar de una forma diferente.
    Además, si una clase hace muchas cosas (porque tiene muchas funciones)... puede haber más de una razón para cambiar.

  A la tercera fue la vencida... Y LO DEJO CLARO: ESTO NO TIENE NADA QUE VER CON CRITERIOS TECNICOS.
  
  Tiene que ver con personas y empresas/organizaciones... y su estructura departamental.
  Nueva y definitiva definición: "Una clase debe atender a un único ACTOR"
  Actor es cualquier TIPO DE USUARIO / DEPARTAMENTO EN MI EMPRESA que pueda tomar decisiones acerca del sistema.

# UML?

En un lenguaje para dibujar gráficos.
Nos ofrece una forma estandarizada de hacer dibujos. En este casos de sistmas informáticos.
Define muchos diagramas:
- Diagramas de casos de uso (CASOS DE USO + ACTORES)
- Diagramas de clases
- Diagramas de secuencia
- Diagramas de máquinas de estados
- Diagramas de componentes
- ...

---

# Patrones de desarrollo

Son formas concretas de escribir un código. 
Si uso esas formas, me resulevo problemas.

Por ejemplo, para evitar pisar (no respetar) el ppo de inversión de dependencia, puedo usar varios patrones:
  Patrón Factory 
  Patrón de inyección de dependencias (Dependency Injection)
  ...


## Patrón de inyección de dependencias.

El más usado hoy en día:
  Spring, .netCore, Angular... Todos esos frameworks usan / facilitan la inyección de dependencias... y por lo tanto, facilitan el cumplimiento del principio de inversión de dependencia.

Dice:
Una clase no debe crear instacias de los objetos que necesita. En su lugar, le deben ser suministradas.


---

# SonarQube

Es una herramienta que analiza el código creado por un desarrolaldor (es una revisión de calidad)... lo que antes hacía un desarrolladores Senior.
Esta herramienta genera el concepto de deuda técnica... principalmente basándose en la cantidad de "code smells" que tiene el código... es decir, "CODIGO QUE ES UNA MIERDA QUE TE CAGAS..." y por ende huele fatal.


---
    svn/cvs
  Las herramientas, los lenguajes, las metodologias, las arquitecturas, los patrones,               culturas....
    git             java            waterfall         monoliticas        inyeccion de dependencias  devops
    maven           python          scrum             microservicios                                pruebas unitarias, integración
    sonarQube       js                                orientadas a eventos

Todo eso evoluciona en paralelo en el tiempo... para resolver los nuevos problemas que vamos encontrando en cada momento.Si saco 
una pieza y la intento mete en otro ecosistema, NO ENCAJA!

Esto no va solo de aprender a usar mejor un lenguaje. Desarrollar software no es picar código.

No puedo llevar Java 17 a un proyecto monilitico conuna metodología waterfall. NO ENCAJA.. o maásbien, no le voy a sacar utiliadd.. y lo seguiré usando como java 8.
No puedo llevar java 8 a un proyecto orientado a componentes desacoplados, con una metodologia ágil.. no es posible!

  java class, interfaces, module
  git   submodules
  mvn   multi-module
  sprint -> Publicar modulos continuamente independientes entre si
  arquitectura de componentes desacoplados -> modulos