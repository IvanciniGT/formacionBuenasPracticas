

REQUISITO DE NUESTRO SISTEMA:-

V1. El sistema debe ofrecer unos tiempos de respuesta aceptables a los usuarios. MIERDA! AMBIGUO
    No es comprobable! No puedo hacer una prueba que verifique el requisito!

    Si empiezo por escribir código... no detecto el fallo en el requisito hasta el final!
    Si empiezo por hacer la prueba, de entrada ya veo que el requisito hace aguas!

V2. El sistema debe responder a las peticiones de los usuarios en menos de 500ms. MIERDA! AMBIGUO

V3. El sistema, montado en un entorno con tales características XXXX, y estando sometido a tal carga de trabajo YYY, debe responder a tal petición ZZZ en el 95% de los casos en menos de 500ms. BIEN! CLARO, PRECISO Y COMPROBABLE!

    Aquí si consigo hacer prueba...             PRUEBA NO FUNCIONAL, RENDIMIENTO, DINAMICA, DE SISTEMA.
    Y se la doy a dev. para que la cumpla!
    Y puede plantearse por ejemplo hacer pruebas unitarias copntra este requisito?
        TODO EL SENTIDO DEL MUNDO

        Voy a mirar la latencia de la comunicación a la BBDD... Cuanto tardo en IR y cuanto tardo en VOLVER.
        150ms! El resultado de esta prueba condiciona totalmente el diseño del sistema!
        En una pantalla no puedo permitirme nunca más de 3 queries... y en la práctica 2 serían muchas!
        Más me vale montar un buen sistema de cacheo para no tener que ir a la BBDD cada vez que un usuario hace una petición!


---


# Arranque de un proyecto.

UML : Casos de uso / Actores

    Estudio de UX

        UserPersona: Vamos a crear personas ficticias que representen a nuestros usuarios/actores, para entender mejor sus necesidades y comportamientos.

            La potencia del UserPersona es impresionante, sobre todo considerando el coste de implementación. (1 mañana)
            La capacidad de :
            - Empatizar al tomar decisiones.
            - Transmitir información al equipo se dispara.

        Planteo un diagrama de secuencia de UML (muy básico.. de casos de uso, con happy path y caminos problemáticos por separado). Esto comienza fijar vocabulario común.

        User StoryBoard: Es una historia que cuenta lo que el usuario quiere hacer con el sistema, desde su perspectiva. Es una forma de capturar los requisitos funcionales de manera clara y centrada en el usuario.

        En el futuro se transformará en un diagrama de secuencia de UML más complejo (que formará parte de la documentación técnica del proyecto - para mis desarrolladores).

                                Requisitos Funcionales 
                                Requisitos no Funcionales

        Defino el MVP (Producto Mínimo Viable) y lo desarrollo. El MVP es la versión más simple del producto que aún puede ser lanzada y utilizada por los usuarios. Es una forma de validar rápidamente las ideas y obtener feedback temprano.

            Estudio mínimo.. y con cabeza y criterio. (si la riego.. como voy refactorizando casa cosa que hago... el impacto de una cagada es poco.)

                Diagramas de componentes
                De cada componente hago sus diagramas de clases... Que puedo hacer varios!
                No me obsesiono con meter en un diagrama todo

            En este desarrollo, le doy mucha importancia al diseño... pero no como una fase previa. Mientras algo el desarrollo.
            Usando pruebas, buenos patrones, principios... conceptos de arquitectura.

        Y a partir de ahí, itero...    


---

> Ejemplo de User Personas.

Voy a hacer un sistema de solicitud de certificado de empadronamiento.

    ACTOR: Ciudadano

        Menchu. Ama de casa de 40 años... con pocos conocimientos informáticos.
        Kevin. Estudiante de 20 años... muy acostumbrado a la tecnoloigía
        Anselmo. Jubilado de 70 años... que ve poco, tiene parkinson y no se le da nada bien la tecnología.
        Les pongo foto, les pongo historia, les pongo sus motivaciones, sus frustraciones... y lo más importante, les pongo sus objetivos a la hora de usar el sistema.

    Si solo llego a esto... Cuando desarrollo no empatizo. No lo tengo en la cabeza. Nadie tiene al "ciudadao" en la cabeza... y por ende las decisiones no se toman bajo el criterio del ciudadano...se toman bajo el suyo... QUES UN USUARIO MUY EXPERIMENTADO A NIVEL TECNOLOGICO y encima EL MAS CONOCEDOR DEL MUNDO del sistema que está desarrollando.


# UX

    Incluye muchas cosas:
    Peter Morvile define el honeycomb de la experiencia de usuario, con 7 elementos:

        Usable: El producto debe ser fácil de usar y entender.
        Desirable: El producto debe ser atractivo y agradable para los usuarios.
        Findable: El producto debe ser fácil de encontrar y navegar.
        Accessible: El producto debe ser accesible para todos los usuarios, incluyendo aquellos con discapacidades.
        Credible: El producto debe generar confianza en los usuarios.
        Valuable: El producto debe ofrecer valor a los usuarios.
        Useful: El producto debe ser útil y satisfacer las necesidades de los usuarios.

    Dentro de el concepto de UX está el concepto de Usabilidad... es uno de los 7.

    Usabilidad. Suena muy subjetivo... Sabeis que está definido en una norma ISO?

    Y hay métricas...
    
        Eficiencia: El tiempo que tarda un usuario en completar una tarea.
                Cuánto le cuesta (en tiempo, clicks, etc) hacer la tarea
        Efectividad: El porcentaje de tareas completadas con éxito por los usuarios.
                Consigue hacer la tarea
        Satisfacción: La satisfacción general de los usuarios con el producto.


# En UML no existe el diagrama de BBDD

En UML existen los diagramas de clases.

Y hay clases que son de tipo ENTIDAD/MODELOS.

Y si pinto en un diagrama de clases solo las entidades/modelos... lo que estoy haciendo es un diagrama ENTIDAD RELACION (que habitualmente tendrá equivalente directo en persistencia en BBDD)


- Contenedores, Docker, Podman                      GUAY
  Si pone por algún lado Kubernetes/Openshift       OTRO TEMA


---

# GIT

Git lo creó Linux Torvalds.
Gitlab, Github, Bitbucket, Azure Devops... que son?

La gran diferencia de Git con respecto a SVN o CVS...
Es que Git es un sistema de control de versiones DISTRIBUIDO, mientras que SVN o CVS son sistemas de control de versiones CENTRALIZADOS.

En CVS había un servidor central, que CONTIENE y CONTROLA TODO EL CODIGO DEL PROYECTO. 
Y luego tienen herramientas cliente que se conectan a ese servidor central para hacer sus operaciones de control de versiones (commit, pull, push, etc).
Una de las mayores MIERDAS de los sistemas centralizados era el concepto de LOCKING. Para evitar conflictos, el sistema centralizado bloqueaba los archivos que estaban siendo editados por un desarrollador, impidiendo que otros desarrolladores pudieran editarlos al mismo tiempo. Esto generaba muchos problemas de productividad y colaboración.

GIT plantea el problema de otra forma radicalmente diferente!
En GIT no hay un servidor CENTRAL QUE CONTENGA TODO EL CODIGO DEL PROYECTO Y LO CONTROLE.
Es más... aunque podemos crearlo (un servidor central que contenga todo el código del proyecto), no querria hacer esto en la santa vida.

CONSECUENCIA: En GIT no hay un sitio que tenga Toda la información del proyecto. Y NO DEBE HABERLO!

git como herramienta (comando) no es un cliente de un servidor.
Git me permite hacer TODO el control de versiones de un proyecto. Tanto en mi máquina como en un servidor que gestione.

En git, cada desarrollador de un proyecto tiene su REPOSITORIO. Y tiene dominio y control total y absoluto sobre su repositorio.

El tema es luego cuando quiero compartir cosas con otras personas.
Para eso git plantea una solución.
Se pueden copiar RAMAS entre repositorios.
Claro.. si en un proyecto estoy trabajndo yo y Menchu... yo no puedo ir a la máquina de Menchu a copiarle la rama... y Menchu no puede ir a mi máquina a copiarme la rama... porque no tenemos acceso a las máquinas del otro.

Entonces git tiene un concepto: Repositorio remoto. Es un tipo especial de repositorio "CAPADO" que no tiene toda la funcionalidad de un repositorio normal (la que tienen los usuarios en sus máaquinas) y que solo usamos para compartir cosas entre los repositorios de los desarrolladores.
Montamos esos repos remotos en máquinas a las que tanto yo como Menchu tenemos acceso, y ahí compartimos cosas entre nosotros.


    Ivan PC
        REPOSITORIO IVAN
            Rama1


Cómo trabajamos en local con git:

# Los tres árboles de GIT

Todo el trabajo y la gracia de GIT está en entender estas 3 zonas de trabajo y como interactuan entre si.

                                    (lo podemos entender como
                                    una carpeta paralela a mi carpeta,
                                    que yo no veo, pero que está)

                                    <------------------- Es lo que git controla ------------------->
    Mi directorio de trabajo            Área de preparación                 Repositorio local
    (mi carpeta)                          (staging area)                    (donde tengo mis ramas)

    Archivo1.txt (v5) ---> git add --->  Archivo1.txt (v4) -> git commit -> RAMA1:
    Archivo2.txt (v1)                    Archivo2.txt (v1)                      C1 [Archivo1.txt v1]
                                                                                C2 [Archivo1.txt v2]
                                                                                C3 [Archivo1.txt v2, Archivo2.txt v1]
                                                                                C4 [Archivo1.txt v3, Archivo2.txt v1]

git status ->  Trabaja mirando las diferencias entre:
    - Mi directorio de trabajo y el staging area
    - El staging area y el repositorio local

git diff me permite consiltar las diferenias entre archivos-... los que quiera.. de donde quiera.

- Quiero mirar la diferencia entre lo que tengo en mi carpeta y el area de staging:
   git diff Archivo1.txt                        Compara v5 con v4
- Quiero mirar la diferencia entre lo que tengo en el area de staging y el repositorio local:
   git diff --staged Archivo1.txt               Compara v4 con v3
- Quiero mirar la diferencia entre lo que tengo en mi carpeta y el repositorio local:
   git diff HEAD Archivo1.txt                   Compara v5 con v3 
- Quiero mirar la diferencia entre lo que tengo en el repo en una versión anterior (C2) y lo que tengo en mi carpeta:
   git diff C2 Archivo1.txt                     Compara v5 con v2
- Quiero mirar la diferenci entre 2 commits anteriores (C2 y C4):
   git diff C2 C4 Archivo1.txt                  Compara v2 con v3

Y esas diferencias se van calculando de forma dinámica.
git log

Para ver el arbol gráfico.
git log --graph --oneline --all

---

# Para que sirve git?

Acceder a versiones anteriores:
- traza de errores                          (git blame)
- recuperación de una versión que funcionaba
- Sacar una funcionalidad que tenñia hecha y luego quité o no la tenía en esta rama (git cherry-pick)
- Ver que he cambiado

Y para esto sabéis que es lo que necesito: UN HISTORIAL DE VERSIONES CLARO Y LIMPIO!

Si no tengo una estrategia clara de COMMITS GIT SE VUELVE INUTIL.
No puedo hacer un commit cada vez que me venga en gana!

Un commit debe contener, idealmente 1 cambio lógico. Si quiero en el futuro puedo deshacer ese cambio (git revert), coger lo que hice y llevarlo a otro sitio (git cherry-pick), 

Pero si un commit tiene 20 cosas o ninguna... el commit no sirve...

Eso es para lo único ue quiero git? NO
También lo uso para otras cosas:
- Generarme puntos de restauración antes de meterme a un refactor.
- Tener una copia de seguridad en otro sitio... que me voy de finde.
- HAcer una copia de lo que llevo, antes de ponerme a trabajar en otro proyecto, que me han pedido que le haga un cambio urgente.

La pregunta.. voy a generar ahí commits? SI
Quiero compartir esos commits con mis compañeros? Quiero que queden grabado en el historial del proyecto? NO

--- Feature1:
    --- C1 [empiezo] -> C2 [he hecho algo] -> C3 [he hecho algo más] -> C4 [refactor] -> C5 [Me voy a la cama] -> C6 [Todo limpio.. feature 1 lista para compartir]
                            sin probar              ya van las pruebas      empiezo a refactorizar
                            pero me voy a comer

Si hago una fusión de esta rama... Todo el historial se fusiona (a priori)... y empiezo a generar u historial que no sirve para nada!

El historial de GIT NECESITA DE MANTENIMIENTO. Semanal o mensual (o los 2) necesito programar una tarea de mantenimiento del historial.
Y Siempre antes de hacer un push necesito limpiar el historial!

    Lo ideal... 
    - que no hubiera generado un historial de mierda! 
       Pero .. no soy un robot...no trabajo linealmente. He querido mis backups.. mis puntos de restauración...
    - hay estrategias para ir dejando el historial limpio:
      - git commit -ammend (esto reescribe el último commit, añadiendo los cambios que tengo en mi carpeta al último commit que hice)   
        a veces me ayuda mucho, a no ir generando un historial de mierda...
        pero soy humano y nmo tan disciplinado... y saldrán eventualidades
      - git rebase --interactive  
        OJO.. la operación más potente y peligrosa que tiene git. Puedo reescribir el historial entero.
            Fusionar commits entre si. Borrar otros, cambiar los mensajes de commits anteriores...
      - a veces solo me interesa compartir en la rama, el resultado
        Y hago un squash de commits. Esto es coger varios commits y convertirlos en uno solo.
            git merge --squash Feature1  

Hay veces que miento deliberadamente al crear el historial. LO FALSEO! De hecho essta es la estrategia preferida a día de hoy, cuando usamos git!


Proyecto librería matematica

--- dev -> C1 [README.md]->C2 [suma] -----------> C4 [suma y resta]
            \             /            \       /
 --- suma   C1 --------> C2 [suma]      \     /  
             \                           \   /
  --- resta  C1 -----------> C3 [resta] --> C4 [suma + resta]

            DEV: C1 -> C2 -> C4
            SUMA: C1 -> C2
            RESTA: C1 -> C3 -> C4


  Cuántos commits tengo ahora?
    C1: README.md
    C2: suma
    C3: resta
    C4: suma + resta

  Mi historial empieza a parecer una tela de araña!.. con commit que no contienen funcionalidades... sino fusiones de funcionalidades. C4??? EIN?
    Que es eso?
        En 6 meses este historial NO HAY DIOS QUE LO ENTIENDA! NO VALE!
            La operación para llevar C4 de resta a dev es un merge de tipo fast forward. COPIAR COMMIT ENTRE RAMAS
            La operación de fusionar C2 y C3 en C4 es un merge recursivo. CREAR UN COMMIT DE FUSION QUE NO CONTIENE FUNCIONALIDAD, SOLO LA FUSION DE FUNCIONALIDAD.

Qué otra estrategia me ofrece git, para fusionar cambios? REBASE!
En muchos (la mayor parte) escenarios, prefiero usar un rebase en lugar de un merge tradicional.

Para fusionar la funcionalidad de C2 y C3, puedo usar un rebase... que evita el C4. Y deja un historial IMPECABLE y LINEAL! (GUAWWWWWWWW)
Falseo la historia real.
- La realidad es que C2 y C3 se han desarrollado en paralelo, y luego se han fusionado entre si.
  Pero a nadie le importa!

Lo que puedo es reescribir el C3, para no fusionarlo a posteriori con el C2... sino que lo absorba, como si el C3 hubiera sido desarrollado a partir del C2.
ESTO ES UN REBASE


REALIDAD
--- dev -> C1 [README.md]->C2 [suma] 
            \             /          
 --- suma   C1 --------> C2 [suma]   
             \                       
  --- resta  C1 -----------> C3 [resta] 

CUENTO LA REALIDAD A MI MANERA!

--- dev -> C1 [README.md]->C2 [suma] --------> C3' [resta] 
            \             /                   /
 --- suma   C1 --------> C2 [suma]           /
                          \                 /       
               --- resta  C2 -----------> C3' [resta] 

    Resultado: 1 única linea de evolución temporal... Aquí no hay spiderman! ni telas de araña!

        DEV   ---> C1 -> C2 -> C3
        RESTA ---> C1 -> C2 -> C3 (igual que la DEV)
        SUMA  ---> C1 -> C2       (una parte de la dev)

        SOLO HAY UN CAMINO

        C1: README.md
        C2: suma
        C3: resta

Un problema (no tanto.. solo es saberlo) de usar el rebase es que reescribe commits.
Si ya he compartido esos commits, la lio parda! De hecho, git no me dejará.

Siempre debo hacer el rebase, antes de compartir mis cambios con la gente! (antes de hacer un push)

Parece poco... llevarlo a meses de proyecto y commits por parte de 4 personas 4 a la semana... FLIPAS!

    EL HISTORIAL ES IMPORTANTISIMO. REQUIRERE MIMO, CUIDADO y MANTENIMIENTO PERIÓDICO!
    NO TODA FUSION SE HACE CON MERGE. ADORAMOS LOS REBASE.
    LOS MERGE ESTAN AHI... Y TIENE SU SITIO

        C2 [suma]  - Al juntarlos, nos damos cuenta que hay que cambiar cosas en C2 y en C3. Cosas que no tendría que cambiar si no los juntase
        C3 [resta] -            La fusión da lugar a nuevo código que quiewro controlar.. Y si desfusiono el día de mañana, este código irá fuera.
                        MERGE!
                        Pero hay pocos casos así!

## Nota sobre conflictos en GIT.

Que tengas conflictos puede ser normal. 2 hemos tocado la misma línea de código.
Que tengamos muchos conflictos NO ES NORMAL. Eso es síntoma de ERROR DE ARQUITECTURA! OJO!!!!

NOTA 2: Git a veces se pone espeso al intentar identificar lo que ha cambiado.. conviene ayudarle.

        ```codigo.java
         public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
         
             public List<Usuario> findByNombre(String nombre);
         
             public List<Usuario> findByEmail(String email);
         
         }
         ```

        ```codigo.java
         public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
             
             public List<Usuario> findByNombre(String nombre);
             
             public List<Usuario> findByEmail(String email);
             
             public List<Usuario> findByTelefono(String telefono);

         }
         ```
        ```codigo.java
         public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
             
             public List<Usuario> findByNombre(String nombre);
             
             public List<Usuario> findByEmail(String email);

             public List<Usuario> findByOtroCampo(String otroCampo);

         }
         ```

Git se basa mucho en los saltos de linea a la hora de detectar cambios.
Siempre meter saltos de linea entre vuestras funciones y entre vuestros bloques de código. Esto ayuda a git a detectar mejor los cambios y a reducir los conflictos.


### Ejemplos curiosos.

    Si tengo un compañero haciendo un bugfix, tocará la linea <version> del archivo pom.xml. 
    Y si yo estoy haciendo una nueva funcionalidad, también tocaré esa línea para actualizar la versión del proyecto.
    Cuando juntemos... conflicto al canto.

    El problema aquí es otro.. es de flujo de trabajo.
    Quiero tocar yo la línea de versión del pom.xml? NO
    - Lo primero... porque si es mi responsabilidad hay una probabildiad enorme de que se me olvide!

    maven tiene su comando para actualizar la versión del proyecto. Y lo que hace es actualizar el pom.xml y hacer un commit con el mensaje "actualizo versión a X.Y.Z"
     $ mvn versions:set -DnewVersion=X.Y.Z -DgenerateBackupPoms=false 
    Y ese comando lo quiero ejecutar desde un programa. Cada vez que llevo commit de una rama a otra quiero que un script establezca la versión del proyecto... En base a que criterio: CHANGELOG!
    El CHANGELOG es un archivo de texto que contiene un historial de cambios del proyecto.
        Y lo tengo organizado por:
        - New features
        - Bugfixes
        - ...
    Depende de lo que añada, así la versión que se establece.
    Y eso lo hace GIT... que es el garante de la versiones!
    Y para eso en git existen los HOOKS. Son scripts que se ejecutan automáticamente en determinados momentos del ciclo de vida de git. Por ejemplo, antes de hacer un commit, después de hacer un commit, antes de hacer un push, etc.

    En ocasiones, hay cierta tendencia a montar este tipo de reglas y validaciones en los pipelines de integración continua.
    No es su sitio. Si el garante de la versión es GIT, eso debería estar en GIT (HOOKS).

    ----dev C1 (1.0.0)  -> C2 (1.1.0) ----- C3' (1.2.0)
             \         /            \      /
      ----suma C1 -> C2 (1.1.0)      \    /
                \                     \  /
      ----resta C1 ------------------> C3' (1.2.0)




    --- release                                       ----C4 (1.1.0-RC1)
                                                     /
    ----dev C1 (1.0.0-dev)  -> C2 (1.0.0-dev) ----- C4 (1.1.0-RC1)
             \                 / \               /
      ----suma C1 ----------> C2  \             /
                \                  \           /
      ----resta C1 ------- C3 ---> C4 ---------
      

---

## BBDD en memoria H2

Esto es una BBDD que arranca en memoria. 
H2 es lo que llamamos un FAKE de una BBDD relacional.
Actua y se comporta como una BBDD real (transacciones...). Pero la persistencia es:
- Local ficheros (no está pensado para concurrencia)
- En memoria (no es persistente, se borra al apagar la máquina)
Es una dependencia a añadir en los pom.xml

Hibernate la carga en automático.
Spring está más automatizado.

---

# Cuando creamos pruebas hay que aplicar los principios FIRST

F - Fast
I - Independent
R - Repeatable
S - Self-validating
T - Timely

## Quiero probar que soy capaz de crear una dato en BBDD (animalito) via un api rest

> Contexto
   Dado que tengo conexión coin el API REST
   Y UN JSON que mandarle con los datos guays de un animalito
> Acción
   Cuando hago una petición POST al endpoint de creación de animalitos, con ese JSON   
> Resultado esperado
  1. Que me devuelva un código de estado 201
  2. Que me devuelva un JSON con el animalito creado, con su id generado por la BBDD
  3. Que el animalito esté realmente creado en la BBDD (puedo comprobarlo con una consulta directa a la BBDD) 


## Quiero probar que soy capaz de recuperar un animalito de la BBDD via un api rest

> Contexto
>   // NO ME FIO DE QUE HAYA O NO UN ANIMALITO ... lo creo.
> La prueba debe ser INDEPENDIENTE y REPETIBLE (posiblemente meta datos aleatorios.)
   Dado que tengo conexión coin el API REST
   Y UN JSON que mandarle con los datos guays de un animalito
   Y dado que hago una petición POST al endpoint de creación de animalitos, con ese JSON   
   Y Que me crea un animalito y me deveuelve un JSON con el animalito creado, con su id generado por la BBDD
> Acción
  Cuando hago una petición GET al endpoint de recuperación de animalitos, con el id del animalito que acabo de crear   
> Resultado esperado
  1. Que me devuelva un código de estado 200
  2. Que me devuelva un JSON con el animalito recuperado, con su id generado por la BBDD
  3. Que el animalito recuperado sea igual al animalito que acabo de crear (puedo comprobarlo comparando los JSONs)   

Entre ejecución y ejecución de pruebas, BBDD Limpia!
ESTO ES LO QUE ENCESITO PARA PRUEBAS:
    - Forma 1: H2 en memoria o similar. Lo más limpio
    - Forma 2: BBDD Real en un contenedor efimero.

    Pero cuando vuelva a ejecutar las pruebas, recreo ese contenedor.

Un JAVA tengo una libreria: Testcontainers, que me permite montar contenedores de BBDD de forma programática, para mis pruebas. Es una maravilla! Y es la estrategia que más me gusta para pruebas de integración. 

Pero ojo.. en pruebas SIEMPRE CADA PRUEBA SUS DATOS... no reuso!

Otra cosa es un entorno de desarrollo... donde quiero jugar.. quiero ir probando yo.. me hace ilusión.

CONTENEDORES!
Con pesistencia!
En el mismo contenedor Al crear por ejemplo una BBDD le meto ya un script con datos para popular la BBDD..

---


## Contenedor

Es una alternativa para distribuir y desplegar software 
con respecto a las VMs o los portables.. o las instalaciones tradicionales.

ES LA FORMA ESTANDAR HOY EN DIA DE DESPLEGAR SOFTWARE.
TODO , TOOOOODOOO Fabricante de software hoy en día, distribuye sus programas como imágenes de contenedor.
TODO el software empresarial hoy en día se despliega en contenedores.

Un contenedor es un entorno aislado dentro de un kernel LINUX donde ejecuto procesos.
AISLADO?
- Tiene su propia configuración de red ( Y su propia IP) en una red privada dentro de mi maquina
- Tienen sus propias variables de entorno
- Tiene sus porpio sistema de archivos (almacenamiento)
- Puede tener limitaciones de acceso a los recursos de hardware del host.

La diferencia grande con respecto a las MVs es que NO PUEDO MONTAR UN SO dentro de un contenedor.
Y es su gracia...
Solo hay un SO  en el host corriendo.
Y eso convierte a los contenedores un una opción ULTRALIGERA para desplegar software frente a las VMs, que necesitan montar un SO completo dentro de cada una de ellas.


Se crean desde imágenes de contenedores (tar) que lleva dentro TODO lo que necesita una app para funcionar (dependencias) y la propia app, y configuraciones por defecto para que funcione.. ya instalado y preconfigurado de antemano.

GNU/Linux (RHEL, Ubuntu, etc) es el sistema operativo más utilizado en servidores empresariales.
Linux no es un SO... es un kernel de SO.. que puedo correr hoy en día dentro de windows.

Esto se maneja con ayuda de un gestor de contenedores: Docker, Podman (redhat), etc.
CUIDADO Kubernetes, Openshift NO SON GESTORES DE CONTENEDORES... Es otra liga. Sirven para montar entornos de producción basados en contenedores.

Lo que hacemos es descargar una imagen de contenedor de un registro. El más famoso Docker HUB
Y la descomprimo
Y arranco la moto
Y en 10 segundo tengo funcionando lo que quiera!
