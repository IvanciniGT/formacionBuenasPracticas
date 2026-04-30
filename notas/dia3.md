

Desarrollador
    COMMIT -> git -> Repositorio Remoto
           --- TAG ->
                    Jenkins, GitlabCI/CD
                            -> Crear un entorno efimero (contenedor)
                            -> Extraerá el repo
                            -> Compilará el código
                            -> Ejecutará ciertas pruebas (unitarias) + algunas de integración
                            -> lo mande a un sonarQube para analizar la calidad del código
                            -> Genere un informe del estado de mi proyecto

                            -> Generar otro entorno efimero más potente (BBDD Real, Redis, Kafka, Servidor de apps)
                            -> Instalar ahí mi programa
                            -> Pruebas a nivel de navegador:
                                Abrir un navegador, ir a la pantalla de login de mi aplicación, escribir un usuario y contraseña, hacer click en el botón de login, verificar que se ha logueado correctamente
                                Ir al formulario de alta.. rellenar unos datos
                                Ir al formulario de busqueda, ver si sale lo que acabo de crear
                                Extraer los datos de la pantalla y ver que son iguales a los que acabo de crear
                                 ^^ AUTOMATIZADO (Selenium)



Frontales                                               Backend
App Web (navegador)
App Nativa IOS
App Nativa Android
IVR (Respuesta de Voz Interactiva)
MCP (Model Context Protocol)
Otros servicios de otras apps / empresas



Cliente 
Navegador ------> Petición --------------------> Servidor   
                <--- HTML----------------------- JSP, ASP, PHP

                HTML? Es un lenguaje orienta a formato / estructura de presentación para seres humanos en un navegador




Clientes
Navegador ------> Petición --------------------> Servidor   
     JS ->                          <--- JSON -- Programas      HTTP/REST
      |
      v
     HTML
Teléfono Android
    Kotlin
      |
      v
    Pantallas
Teléfono IOS
    Swift
      |
      v
    Pantallas
IVR
    JSON ---> Petición a un programa de TTS (Text To Speech) -> WAV / MP3
    que reproduce por un canal de voz


---

# Sistema de Animalitos Fermin
                                                                                                                              BATCH SQL
FRONTALES                               BACKEND                                                                                  vvv
-----------------------------------     ---------------------------------------------------------------------------------------------------
Navegador               Servicio
  Formulario              POST    ->API<-  ControladorHTTPRest   VeterinarioServicio              RepositorioPostgres            BBDD
  Veterinario                       REST                                                          ProgramaEnvíoDeEmails          Postgres
                                           ControladorSOAP
                                           ControladorGRPC
    Datos del perrito
    Datos de la persona

App Android
  Formulario

RESPONSABILIDAD:                                                                                                                PL-SQL
    Recoger datos  < USUARIO (UX)                                                                                               GARANTE DEL DATO!
                      Mandar datos a un 
                      Backend < BACKEND (API)
                                        Exponer la funcionalidad 
                                        de un servicio
                                        mediante un determinado protocolo
                                                            Lógica de negocio
                                                            sobre Operaciones VETERINARIAS
                                                            Solicitar Persistencia             Meter Datos BBDD
                                                            Y solicitar envío de Email         Enviar email

                                                            solicitarCita()                    guardarCita()
                                                                                               enviarEmail()

solicitarCita(){
    repositorioDePersistencia.guardarCita()
    servicioDeEmail.enviarEmail()
}

FECHA cita: 2024-06-30              BBDD DATE -> IF (tiene formato de fecha) Pa dentro ELSE OSTION! -> (No es lógica de negocio.. es lógica de DATO)
    No se pueden pedir citas con menos de 2 días de antelación. ---> ESTA VALIDACION VA A CAPA DE SERVICIO (lógica de negocio)

Validación: Formato del DNI (8 números + Letra que encaje con el número)
    IF:


Igeniería de software: NO ES UNA CIENCIA EXACTA... ninguna ingeniería lo es.
Trabajmos con RESTRICCIONES: Tiempo, recursos, conocimiento, herramientas.
Hago lo mejor que puedo con lo que tengo!
Hay muchas opciones... busco la mejor que puedo dar... con las restricciones que tengo.


J2EE -> JEE

    Colección de Estandares acerca de cómo montar apps
    JPA: Java Persistence API -> Especificación de cómo hacer persistencia en Java de objetos directamente a BBDD (Hibernate)

La tenemos igual en .net

    Lo tenemos mendiante una librería que se llama Entity Framework

En python
    Tenemos SQLAlchemy

Estas librerias son lo que llamamos ORM (Object Relational Mapping) -> Mapeo de objetos a tablas relacionales

Yo no escribo ni un SQL:
    INSERT INTO CITA (ID, FECHA, DNI) VALUES (1, '2024-06-30', '12345678A') Ni de broma

    Lo escribe el ORM por mí:
    Cita cita = new Cita(1, LocalDate.parse("2024-06-30"), "12345678A");
    repositorioDePersistencia.guardarCita(cita);
        Y el ORM me genera una clase JAVA, C#, Python.. con las queries...
    Y acomodada la BBDD que hay detrás los SQLs..
    Es decir, que si uso ORACLE, el ORGM usa el dialecto SQL de oracle
    Si mañana cambio a MySQL, el ORM se encarga de generar los SQLs con el dialecto de MySQL

El ORM se encarga de crear la BBDD (Las tablas)... Yo no voy a escribir iun script SQL del tipo:

CREATE TABLE CITA (
    ID INT PRIMARY KEY,
    FECHA DATE,
    DNI VARCHAR(9)
); EIN????

class Cita {
    Long id;
    LocalDate fecha;
    String dni;
}

Ni de broma. No por vaguería... Porque si lo hago tengo 2 fuentes de verdad en mi proyecto.. que pueden quedar dessincronizadas = RIESGO ALTO en mnto y evolución


---

Formas de enfrentarse a un desarrollo:
- Desarrollo bottom-up: Empiezo por las clases más concretas (Repositorio...) y voy subiendo hasta llegar a la capa de presentación 
  - Si tengo muy claro lo que quiero montar: ESTE ES MAS EFECTO, aunque potencialmente MÁS RAPIDO.
  - Lo tengo que tener claro... si no corro el riesgo de meter la pata y que luego me falten cosas.. o que haya cosas que necesite de otra forma.
- Desarrollo top-down:  Empiezo por la capa de presentación (Formulario...) y voy bajando hasta llegar a la capa de persistencia
  - Si no tengo muy claro lo que quiero montar: ESTE ES MAS ADECUADO.. aunque potencialmente MAS LENTO
- Mixto

---

# TDD (Test Driven Development)
- Hago pruebas que fallen (ROJO)
- Escribo el mínimo código para que se pongan en verde (VERDE)
- Refactorizo el código para que sea lo más limpio posible (REFACTOR)

Al trabajar con TDD lo que hacemos es pensar en la función más básica que pueda crear... y la voy complicando .. poco a poco.


Cuando usamos TDD, las pruebas dejan de ser solo pruebas:
- Son pruebas, porque verifican que el código hace lo que se espera de él
- Son los requisitos del sistema, porque definen lo que el sistema tiene que hacer
- Nos ayudan a definir la arquitectura del sistema, porque nos obligan a pensar en la estructura de nuestro código para que sea testeable (y eso suele ser una buena arquitectura)
- Las pruebas van definiendo el API.

Primero hago el código.. y en mi código escribo: "No se encuentra el idioma"
Y luego hago una prueba a ver si mi código escribe el mensaje: "No se encuentra el idioma"
 No es absurdo?

---

Cambio la forma... el orden:
1. Hago una prueba donde digo que la función debe escribir el mensaje "No se encuentra el idioma"
   REQUISITO
2. Hago el código para que saque ese mensaje
   CODIGO

Aquí ya no me siento imbecil. 

Esto me aporta también TDD... SENTIDO A MI EXISTENCIA COMO PROGRAMADOR al hacer pruebas.

---

# Nuevo principio de desarrollo de software... Muy importante: DRY

Don't Repeat Yourself -> No te repitas a ti mismo

A veces se subestima este principio.. Y se traduce en algo tan simplón como: 
- Reutiliza código, no lo copies y pegues

Pero vas más allá. No quiero repetirme en nada de lo que hago. Ni en el código, ni en los requisitos, ni en las pruebas, ni en la documentación, ni en los datos de prueba, ni en las herramientas que uso, ni en los procesos que sigo...

Este principio se enuncia en un libro: "The Pragmatic Programmer" de Andrew Hunt y David Thomas





if (condicion)

    9 líneas de código

else

    1 línea de código

% Cobertura en líneas tengo si hago una prueba que cumple la condición? 90% de las lineas 

% Cobertura de caminos? 50% de los caminos


---


Para un proyecto java, para mandarlo a mevn, lo mas sencillo es
Usar:
mvn sonar:sonar -Dsonar.projectKey=diccionarios -Dsonar.host.url=http://localhost:9000 -Dsonar.login=sqa_df861bae4aa3f7273ac560717352103dfb1cb9bf

Sonar, tiene plugions para los lenguajes más usados:

.net: dotnet sonarscanner

Luego tiene una forma genérica de llamar a sonar.. para cualquier lenguaje.




mvn compile
mvn test
mvn verify
mvn sonar:sonar -Dsonar.projectKey=diccionarios -Dsonar.host.url=http://localhost:9000 -Dsonar.login=sqa_df861bae4aa3f7273ac560717352103dfb1cb9bf

---

El siguiente paso natural, sería montar un pipeline de CI (Integración continua), de forma que:
- Cuando haga commit, en automático se llamen a todos esos comandos.
Espo puedo hacerlo con Jenkins, con Gitlab CI/CD, con Github Actions, con Azure DevOps, con Bitbucket Pipelines... hay muchas opciones.

Este repo , lo tenemos en Github, así que lo más sencillo es usar Github Actions, que es la herramienta de CI/CD de Github.

Lo que pasa es que tenemos muchas cosas, en el repo (notas... ejemplos..)
no solo el proyuecto diccionarios.

Habrá que avisarle! a Github Actions que solo ejecute el pipeline con lo que hay en la carpeta diccionarios.

En githubactions, no vamos a configurar el sonarqube... ya que githubactions no tiene acceso a mi sonarqube de mi máquina.
Pero.. github actions tiene su propio "sonarqube"... que se llama CodeQL. Es un servicio de análisis de código que ofrece Github. Es un poco más limitado que sonarQube, pero es gratis y fácil de configurar.

