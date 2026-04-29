# Pruebas

## Vocabulario en el mundo del testing

- Causa raíz   Es la causa que provocó un error humano.
                Me despisté, falta de atención, cansancio, falta de conocimiento, presión...
- Error     Los humanos cometemos ERRORes.
                Fallo al medir una pata
- Defecto   Al cometer un error, podemos meter un DEFACTO en nuestro producto.
            Un defecto es la cicatriz que queda en el producto debido a un error humano.
                La mesa tiene una pata más corta
            Los defectos es lo que podemos arreglar... en inglés los llamamos BUGS.
- Fallo     Es una manifestación de un defecto.
            Desvicación con respecto a lo esperado del producto.
                Cuando uso la mesa y se cae todo lo que tenía encima por inestabilidad de la mesa

## Para qué sirven las pruebas?

- Para garantizar el cumplimiento de unos requisitos (funcionales o no funcionales).
- Para detectar la mayor cantidad posible de defectos en el producto antes de su entrega al cliente.
  Cómo:
    - Usar el producto para tratar de provocar un FALLO. Con la información que recopilamos, tratamos de identificar el defecto que lo provocó.
        PRUEBAS DINAMICAS 
    - Buscando defectos directamente, sin necesidad de provocar un fallo. Por ejemplo, revisando el código fuente, o el diseño, o la documentación... para tratar de identificar defectos.
        PRUEBAS ESTATICAS  (SonarQube)
- Recopilar la mayor cantidad posible de información en caso de fallo, para facilitar el proceso de DEBUGGING (Identificar el defecto que provocó el fallo).
- Para aprender de mi producto y extraer conocimiento (know how).
- Para parar a veces y tratar de identificar las causas RAICES de los errores... y proponer acciones preventivas para evitar que se vuelvan a cometer.
- Para saber que tal va el proyecto!

- Como ayuda en el proceso de desarrollo (TDD, BDD, ATDD....)

## Tipos de pruebas

Las pruebas las clasificamos en base múltiples taxonomías, paralelas entre si (no excluyentes). Por ejemplo:
Cualquier prueba prueba una sola cosa!

### Depende el objeto de prueba

- Pruebas funcionales        (las que se centran en requisitos funcionales)
- Pruebas no funcionales     (las que se centran en requisitos no funcionales)
  - Pruebas de carga
  - Pruebas de estres
  - Pruebas de rendimiento
  - Pruebas de seguridad
  - Pruebas de UX
  - Pruebas de HA
  - ...

### En base al procedimiento de ejecución

- Pruebas dinámicas     Las que implican usar el producto para tratar de provocar un fallo. 
- Pruebas estáticas     Las que no implican usar el producto para tratar de provocar un fallo (revisando el código fuente, o el diseño)

### En base al conocimiento que tenga del objeto de prueba

- Pruebas de caja negra     Cuando desconozco o no me importa cómo está construido el producto, y me guío por lo que se espera de él.
- Pruebas de caja blanca    Cuando uso el conocimiento que tengo del producto para diseñar mis pruebas.

### En base al ámbito (contexto) o scope de las pruebas

- Unitarias     Se centra en una característica de un componente AISLADO del sistema.

    Me llegan los sillines de la bicicleta... que hago con ellos (500 cajas de sillines)... al trastero, hasta que llegue el. resto de componentes? NO... y si han venido mal?
    LOS PRUEBO:
        - Medirlo (prueba estática)
        - Monto un bastidor de pruebas (4 hierros mal soldaos)... y pongo el siilín encima:
          - Siento a un individuo de 140kgs.. a ver si aguanta el sillín...             (prueba dinámica y de carga)
          - Giro el bastidor a ver si no resbalo...                                     (prueba dinámica y de seguridad)
          - Le froto con una lija simulando que me subo y bajo 5000 veces               (prueba dinámica y de estres)
          - Me subo 5 horas.. a ver si me duele mucho el culo                           (prueba dinámica y de UX)
          - Se lo enseño al usuario a ver si le gusta...                                (prueba dinámica y de UX)
    
    Me llega el sistema de frenos.
    LO PRUEBO:
        - Monto un bastidor de pruebas (4 hierros mal soldaos)... y pongo el sistema de frenos encima:
          - Aprieto la palanca de frenos (sistemadDeFrenos.apretarPalanca();)
          - Que compruebo?
            - Que se cierran las pinzas.
            - Que se cierran con suficiente fuerza. Cómo lo mido? Puedo poner un sensor de presión entre las pastillas de freno.
        No se trata de no usar otras cosas al hacer la prueba.. Se trata de usar cosas en las que CONFIO al 100%
            El bastidor son 4 hierros soldados.. eso no se cae. Eso sujeta firme
            El sensor está calibrado y me da una medida fiable de la fuerza que se ejerce entre las pastillas de freno.

        Pregunta: El bastidor y el sensor, los entrego? son parte de la bici? NO.. solo los uso para las pruebas.
        PERO TENDRÉ QUE PRESUPUESTARLOS.

        Como se le llama al sensor y al bastidor en el mundo del software? TEST-DOUBLES (dobles de prueba)
        - El primero que hablo de ello guay es Martin Fowler
        - Otro que tiene un articulo guay explicando los distintos tipos es UNCLE BOB: The little mocker
        Hay 5 tipos de test-doubles:
          - Dummy
          - Stubs
          - Fakes
          - Spies
          - Mocks
    Si consigo hacer todas las prueba unitarias de todos los componentes, y pasan.. tengo garantia de que la bici está bien?
    Qué gano haciendo estas pruebas: CONFIANZA + 1 , vamos BIEN!

- Integración       Se centra en la COMUNICACION entre 2 componentes del sistema.

    Cojo el sistema de frenos y la rueda... y quiero hacerles una prueba de integración.. Se llevan bien ?
        - Monto un bastidor de pruebas (4 hierros mal soldaos)... y pongo el sistema de frenos encima y la rueda entre las pinzas de freno.
          - Le pego un viaje a la rueda.
          - Aprieto la palanca de frenos (sistemadDeFrenos.apretarPalanca();)
          - Que compruebo?
            - Que la rueda se para... y mira que no!
              Mierdas! la rueda es demariado estrecha y las pinzas por más que las ajuste no llegan a tocar la llanta!
                El sistema de frenos es defectuoso? NO
                La rueda es defectuosa? NO
                El problema es la comunicación entre ellos.
                Ese sistema de frenos no es capaz de COMUNICAR LA ENERGIA DE ROZAMIENTO A ESA RUEDA.  

    Si consigo hacer todas las prueba de integración de todos los componentes, y pasan.. tengo garantia de que la bici está bien?
    Qué gano haciendo estas pruebas: CONFIANZA + 1 , vamos BIEN!, voy dando pasos en firme.

- Sistema           Se centran en el comportamiento del sistema en SU CONJUNTO
        Tengo la bici montada... la echo a andar a 30kms por hora y aprieto el freno... para en menos de 5 segundos? 

        Monto a un tio (mochila en la espalda.. bocadillo de chorizo y agua a tutiplen.. pa'Cuenca!)
    Si consigo hacer todas las prueba de sistema, y pasan.. tengo garantia de que la bici está bien? SI!

    Y en ese caso, necesito hacer pruebas unitarias y de integración? NO!
        Las pruebas unitarias y de integración tien su momento. Si ya tengo bici que funciona, ya pa qué?
    
    Si consigo hacer todas las prueba de sistema, y pasan....
        1. Cuando puedo hacer estas pruebas? cuando tengo bici (cuando tengo producto entero montado).. y hasta entonces? voy a ciegas?
        2. Y si no pasan (que será lo habitual) donde está el problema? NPI ,... desmonta la bici y ponte a averiguar!

    Ya tengo una BICI COJONUDA... sin defectos (o pocos...) que funciona...
    Le gustará y servirá al cliente? NPI... 

- Aceptación
  Le presento el producto al cliente y que haga sus pruebas.. a ver si le encaja o no.
  Puede habar habido problemas en la definición de requisitos.. puede ser que no tuviera claras las cosas.
  Puede ser que yo no haya pillado bien algunos temas
  Puede ser que hayan cambiado cosas en el tiempo.

## Definición de pruebas

Una prueba siempre tiene 3 partes:
- Contexto              GIVEN, DADO
- Acción                WHEN, CUANDO
- Comprobación          THEN, ENTONCES


### Cobertura de código:

% de lineas de tu código que son ejecutadas cuando se ejecutan las pruebas automatizadas de tu código.
80-90% es un buen número.

---

Extraído del manifiesto ágil:

> El software funcionando es la MEDIDA principal de progreso.   De hecho, esto define un indicador para un cuadro de mando.
                                                                     ***111

                                        Cópula
                                      --------------------
La MEDIDA principal de progreso es El software funcionando. 
   ------
   Núcleo
------------------------------- --------------------------
        Sujeto                          Predicado

La forma en la que voy a medir qué tal va el proyecto es mediante el concepto "Software funcionando".

La pregunta es ¿qué es software funcionando?

Software que hace lo que se espera de él y que está construido de la forma que se espera que esté construido.

- Quién dice eso?
  - EL CLIENTE! Sin sentido.
  - Las pruebas! son las que me dicen si el software hace lo que se espera de él o n, y si está construido de la forma que se espera que esté construido o no.

    El cliente AYUDA un poco (a veces desayuda) a definir los requisitos (principalmente funcionales y de UX).
    La responsabilidad de la definición de requisitos es MIA! Y luego haré pruebas acordes a esos requisitos.
    Y construiré un sistema que cumpla esos requisitos, y luego haré pruebas para comprobar que el sistema cumple esos requisitos.

    Otra cosa... es que luego a mi cliente no le guste o sirva mi producto!

> Por qué esto está en el manifiesto ágil?

El software funcionando es la MEDIDA principal de progreso.
Porque antes no se hacía así.

Qué usábamos antes para "saber" cómo iba el proyecto?

- Preguntar a los desarrolladores... Menchu, cómo lo llevas con los R3,4,5? GUAY!
- Mirar las líneas de código que se habían escrito por semana.












# Sistemas de control de versiones (GIT)

## git?

### COMMIT en git?

Una foto del proyecto en un momento dado del tiempo.

Tengo el día 1, un archivo con 500 líneas de código.. y hago commit
Le añado 5 líneas el dia 2... y hago commit día 2

La pregunta clave... en el commit del dia 2, tengo las 505 líneas o sólo las 5 líneas nuevas? LAS 505 líneas! ES UN BACKUP COMPLETO DEL PROYECTO EN ESE MOMENTO DEL TIEMPO.

Sistemas de control de versiones como svn o cvs guardaban incrementales. GIT guarda TODO cada vez que se hace un commit.
Y aunque suene raro, es lo que hace que git funcione TAN RAPIDO!

Esos backups (commits) se guardan de forma secuencial. Si es necesario saber que diferencia un commit de otro, se calcula bajo demanda... y no se cachea!

En que se diferencia git de un sistema de backups?

# RAMAS: BRANCHES

Qué es una rama?

Una linea de evolución del código paralela a otras líneas de evolución del código.
El código va evolucionando de forma natural de distintas formas en paralelo. Cada linea de evolución la tratamos en una rama diferente.

## Ramas en git

Una de las mayores fuentes de problemas al trabajar con git es que el equipo no haya definido o no tenga clara la estrategia de ramas que va a usar. ESTO ES LO MAS IMPORTANTE DE TODO EN GIT... y lo que muchas veces pasa desapercibido.

### Siempre tendremos una rama master -> main

Qué reglas de oro tiene la rama master -> main?
- El código en esta rama se considera APTO para producción
- NUNCA, bajo pena capital, se puede hacer un commit en la rama main (de hecho para evitar tentaciones o errores se suele bloquear/proteger)
  Solo podemos copiar a ella commits que tengamos en otras ramas! 

### Siempre tendremos una rama desa, desarrollo, dev, develop, development

Qué reglas de oro tiene la rama de desarrollo?
- El código en esta rama se considera APTO para la siguiente release
- NUNCA, bajo pena capital, se puede hacer un commit en la rama de desarrollo (de hecho para evitar tentaciones o errores se suele bloquear/proteger)
  Solo podemos copiar a ella commits que tengamos en otras ramas! 
  NOTA: Si estoy montando un proyecto con mi primo, esta regla la puedo pasar por alto... Pero si estoy en un equipo profesional con varias personas trabajando en un producto que va a evolucionar a lo largo del tiempo, esta regla es FUNDAMENTAL!

A partir de ahí... podemos crear nuevas ramas... ya depende de lo que yo defina con mi equipo:
- Ramas de feature
- Ramas de bugfix
- Ramas de release

### Ejemplo de lo que sería un buen flujo de trabajo con git para un proyecto profesional de tamaño medio con varias personas trabajando en él

                    ----main-------------------- C6                 C6: tag v1.0.0 -> v1.0.1, v1.0.2, v1.0.3
                                                 /     PA
                    -----release -------------- C6               C6: tag v1.0.0-RC1 -> RC2, RC3
                                               /    PS
    -----dev ---- C1 ------------- C3 ------- C6                C6: tag v1.0.0-desa
                    \             /  \       /
        ---feature1- C1 -> C2 -> C3   \     /  PI
                      \                \   /  
        ---feature2-- C1 -> C4 -> C5 ---> C6
                                   PU     ^^
                                          Aquí es donde puede haber conflictos... y es mi responsabilidad (dueño de la feature2) resolverlos

    C6 = C5 + ( C3 - C5 )       git merge tradicional ESTO PROHIBIDO... a rama dev. Pueden aparecer CONFLICTOS
    El copiar commit de una rama a otra es :    git merge -ff (fast forward): COPIA COMMITS ENTRE RAMAS
                                                Pero, solo se permite si no se pierde código.

    En C5, antes de traerme dev, y mirar si mi código se INTEGRA bien con lo ya aceptado para la siguiente release, tendrán que pasar todas mis pruebas unitarias. Es decir, que mi componente funcione al menos de forma aislada!

    En C6, antes de subir a dev, tendrán que validarse todas las pruebas de integración... para saber que componente que voy a subir para la próxima release, se integra bien con el resto de componentes que ya están aceptados para la siguiente release.

    Cuando subo a release desde desarrollo? Cuando se pasan las pruebas de sistema

    Cuando subo a main? Cuando el cliente me diga que el producto le vale: Cuando se pasan las pruebas de aceptación

    Esto me garantiza cierto nivel de calidad en mi producto.


### Pull Request o Merge Request 

Esto es un acto BUROCRATICO que algunos servicios de alojamiento de repositorios remotos de git ofrecen (GitHub, Gitlab, Bitbucket...).
Abro una solicitud de fusión de cambios.
Tengo algo desarrollado en mi rama feature2, y quiero subirlo a dev.
Como no se fían de mi, me tienen bloqueado el poder hacerlo yo...
Solo hay 2 tios/tias, que tienen ese permiso configurado en gitlab.
Les pido que revisen mi código para integrarlo (fusionarlo) con el código que ya está en dev.
ABRO UNA.   
    VVVV                                        VVVVVVVVVV
    REQUEST                                     MERGE o PULL

Eso, salta una notificación en gitlab a las personas de turno... donde pueden consultar con sus ojitos un formulario que he rellenado con mis manitas pidiendo la fusión.
Gitlab, Guthub, etc... suelen ayudar a estas 2 personas que deben aprobar las fusiones de cambios...
Y para ello:
- Mandan el código que se quiere integrar a una revisión de calidad primero.
  - Si el código tiene SMELL CODES
  - Si el código no tiene suficiente cobertura de pruebas unitarias
  - Si el código no sigue las reglas de estilo de la empresa
  - Si el código tiene vulnerabilidades de seguridad
  - Si el código no supera todas las pruebas automatizadas que se hayan creado. 
  En automático se rechaza la solicitud de fusión, y se le dice al desarrollador que tiene que arreglar esos problemas antes de que se pueda revisar su código. 
- Si el código pasa la revisión de calidad, entonces se le asigna a una persona para que revise el código manualmente.
  Se le muestra toda la información, el código, etc... y pueden aprobar la fusión.. para que gitlab, github o el que sea HAGA EL git merge!

Esto tiene sentido en equipos grandes, con gente que rota mucho y donde no tengo confianza en el código que generan mis desarrolladores.

Por supuesto también en proyecto Opensource.

Por ejemplo: Linus Torvalds, el creador de Linux, sigue siendo LA UNICA PERSONA que tiene permiso para hacer merge en la rama master de Linux. Cualquiera puede proponer cambios, pero solo él puede aprobarlos y fusionarlos.

# Metodologías y culturas de desarrollo

Después del caos de la crisis del software de los 60, surgen las metodologías de desarrollo hoy en día llamadas "tradicionales": Waterfall, V, RUP, etc... que se caracterizan por ser metodologías secuenciales, con fases bien definidas, y con una fuerte orientación a la documentación.

    Toma de requisitos -> plan -> análisis -> diseño -> implementación -> pruebas -> despliegue

Estas formas de trabajo nos daban muchos problemas. OYE los sistemas salían.. y funcionaban bien... pero eso no significa que no tuvieramos problemas... o que no pudieramos hacer las cosas de mejor forma.

Qué problemas teníamos?
- Cambios en los requisitos: Cuando veía el cliente mi producto? Al final... cuando estaba acabado. FEEDBACK RAPIDO
- Cuando hacía pruebas? Al final... qué tipo de pruebas hacía (de sistema, ya con el sistema montado)
- Y cómo sabía como iba? Preguntando al equipo... JAJAJAJAJAJAJ! No lo sabía.
- Y si fallaba luego algo? A rehacer medio código!

    ENCAJA ESTA FORMA DE TRABAJO, con el flujo de GIT que os he contado antes? NO


    HITO1           10-Mayo  -> **R1, R2, R3**
        Qué pasaba si el día 10 de mayo no estaba el R3?
            - Hostías pa' tos los laos!
            - Alarmas, vamos con retraso
            - Replanificación del HITO1: nueva fecha 20 de mayo!

    HITO2           10-junio -> R4, R5, R6

    HITO3           10-julio -> R7, R8, R9

    los hitos eran para control interno

En esto es en lo que estuvieron trabajando cuando sacaron el manifiesto ágil.

- FEEDBACK RAPIDO: Haciendo entregas continuas al cliente (cada mes, cada 15 días, cada 6 semanas...)
  - Le voy dando el producto de forma INCREMENTAL... no al final!

    SPRINT1        **10-Mayo**  -> R1, R2, R3
        Qué pasa si el día 10 de mayo no está el R3?
            - Hostías pa' tos los laos!
            - Alarmas, vamos con retraso
            - Replanificación del R3. Se pasa al siguiente SPRINT (a la siguiente entrega)
            - PERO EL DIA 10 de mayo, si o si, vamos a producción con lo que hay R1+R2

        INSTALACION EN PRE y PRUEBAS A NIVEL DE PRODUCCION
            Pruebo el R1, R2 y R3
        INSTALACION EN PRODUCCION

    SPRINT2        10-junio -> R4, R5, R6

        INSTALACION EN PRE y PRUEBAS A NIVEL DE PRODUCCION
            Pruebo el R4, R5 y R6? + R1, R2 y R3 (regresión)
        INSTALACION EN PRODUCCION

    SPRINT3        10-julio -> R7, R8, R9

        INSTALACION EN PRE y PRUEBAS A NIVEL DE PRODUCCION
            Pruebo el R7, R8 y R9? + R1, R2, R3, R4, R5 y R6 (regresión)
        INSTALACION EN PRODUCCION

    Los sprints o iteraciones implican paso a producción!
    
    Esto ha dado muy buen resultado a la hora de gestionar proyecto, y de tener feedback rápido del cliente.
    PERO no todo ha sido positivo! Que estas forma nuevas de trabajo han venido con nuevos problemas!

    Con estas metodologías, las pruebas y las instalaciones en producción se multiplican! MUCHO!

        Y la pregunta es: 
        DE DONDE SALE LA PASTA? Y LOS RECURSOS? Y EL TIEMPO? PARA HACER TANTAS PRUEBAS Y TANTAS INSTALACIONES?
        Y a respuesta es clara: NI HAY PASTA, NI HAY RECURSOS, NI HAY TIEMPO

        UNICA solución? AUTOMATIZAR las pruebas, las instalaciones... todo lo que pueda AUTOMATIZAR! Jenkins, Gitlab CI/CD...

    No puedo ir a una metodología ágil sin abrazar una cultura de DEVOPS, sin una cultura de AUTOMATIZACIÓN!

---

# DEVOPS

Es una cultura, un movimiento, una filosofía... que defiende la AUTOMATIZACIÓN.
Es imponernos una cultura en la empresa de decir, CHIC@S VAMOS A TRATAR DE AUTOMATIZAR TODO LO QUE PODAMOS AUTOMATIZAR!
Que quiero automatizar, todo lo que hay entre el DEV y el OPS (operaciones, producción) DEV->OPS.

Devops viene con adicionalmente con un cambio de paradigma... de forma de entender el ciclo de vida del software.

Queremos automatizar TODO:

                    Automatizable?                  HERRAMIENTAS?

    PLAN                POCO
    CODE                CADA DIA MAS
    BUILD               TOTALMENTE
        (empaquetado)
        Huevo de ficheros .java, .c ,.js, xml, json -> ARTEFACTO ENTREGABLE!    
                                                    .net    dotnet, msbuild, nuget
                                                    java    maven, gradle
                                                    js      npm, yarn
                                                    ...
                                                    ant
                                                    docker
    TEST
        Diseño de la prueba     CADA DIA MAS
        Ejecución de la prueba  TOTALMENTE
                                                    Frameworks de pruebas:
                                                        JUNIT, TESTNG, MOCHA, JEST, PYTEST, ...
                                                        Pruebas de UI WEB: SELENIUM, CYPRESS, KARMA...
                                                        Pruebas de APIs HTTP: POSTMAN, REST ASSURED, SOAPUI, ReadyAPI, Karate...
                                                        Pruebas de rendimiento: JMeter, Gatling, Locust...
                                                        Pruebas de seguridad: OWASP ZAP, Burp Suite...
                                                        Pruebas de UI Mobile: Appium, Espresso, XCUITest...
                                                        Pruebas de UI desktop: WinAppDriver, Winium, Pywinauto...
                                                        Pruebas de calidad de código: SonarQube, Checkstyle, PMD, FindBugs...
                                                        ...
        Pregunta... Dónde hago las pruebas?
            - En la máquina del desarrollador?          NO. No me fío! Su entorno está MALEAO!
            - En la máquina del tester?                 NO. No me fío! Su entorno está MALEAO!
            - En un entorno de pruebas creado para el proyecto? PRE, Q&A, Test
                                                        Antes si. Ya no.
                                                        Lo de tener un entorno de pruebas... es de otra época!
                                                        Después de 10 instalaciones el servidor está MALEAO!
            - Hoy en día creamos entornos de pruebas efímeros....
              Como los kleenex... los uso y los tiro!   Los creo con docker, terraform, kubernetes... y los destruyo cuando acabo de hacer las pruebas. 
    ----------------------------------------------------> INTEGRACION CONTINUA
        Tener CONTINUAMENTE en el entorno de INTEGRACION la última versión del código de los desarrolladores sometida a pruebas autoamtizadas.
        Para obtener QUE? CUAL ES EL PRODUCTO, EL ENTREGABLE de un pipeline de INTEGRACION CONTINUA (CI)?
            UN INFORME DE PRUEBAS EN TIEMPO REAL ! Para qué? VER ***111

    RELEASE                     TOTALMENTE
        Acto de poner en manos de mi cliente la última versión de mi producto... el artefacto.
    ----------------------------------------------------> ENTREGA CONTINUA (Continuous Delivery)
    DEPLOY                      TOTALMENTE
        Incluso la creación de infraestructura!
    ----------------------------------------------------> DESPLIEGUE CONTINUA (Continuous Deployment)
    OPERATE                     TOTALMENTE (kubernetes, ...)
    MONITOR                     TOTALMENTE
    -----------------------------------------------------> DEVOPS

Todo eso son autoamtizaciones de PRIMER NIVEL...
Pero quien le da a play al SELENIUM? 
- O al docker?
- O al maven: mvn clean install?

YO CON MIS MANOS!
Eso si... una vez que tengo estas automatizaciones de primer nivel, puedo plantearme un segundo nivel de automatización:

Puedo montar un script (pipelines) de automatización.. que ORQUESTE la llamada a todas esas automatizaciones de primer nivel.
Esto es lo que hace un JENKINS, un GITLAB CI/CD, un AZURE DEVOPS, un TEAMCITY, un BAMBOO...o TRAVIS CI, CIRCLE CI, etc...

# Automatizar?

Es crear una máquina (o cambiar el comportamiento de una mediante programas) que haga lo que antes hacia un humano, con sus manos.

Por ejemplo: Puedo automatizar el lavado de la ropa (LAVADORA)
Incluso puedo cambiar el comportamiento de esa máquina (PROGRAMAS DE LAVADO)

En nuestro caso, la máquina es la COMPUTADORA...
Y una automatización = CREAR UN PROGRAMA para que la computadora haga lo que antes hacía un humano, con sus manos.

Tengo una persiana... que subo y bajo con una cuerdita.
Quiero automatizar. Cambio la cuerdita por un motor... y pongo un controlador con un botón de SUBE Y BAJA.
Ya no tengo que estar ahí con la cuerdita.

Ahora bien... si tengo hechas las automatizaciones de primer nivel:
- Poner un motor a mi persiana

Puedo plantearme un segundo nivel de automatización: Puedo poner un sensor de luz, y programar el motor para que suba la persiana cuando haya mucha luz, y baje la persiana cuando haya poca luz. O prefijada a ciertas horas del día.

Esto es un segundo nivel de automatización. AQUI YA NO ES NECESARIA INTERVENCION HUMANA.
Es posible ir a este segundo nivel de automatización sin tener el primero? NO