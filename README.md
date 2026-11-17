# Batalla Naval

**Obligatorio de Diseño y Desarrollo de Aplicaciones — 2026**  
**Grupo:** N4B

Aplicación web del juego Batalla Naval desarrollada con **Java, Spring Boot y JavaScript**. Permite crear y preparar batallas, posicionar una flota, jugar contra una máquina con diferentes tácticas y consultar el estado de todas las partidas desde una Sala de Operaciones. Las actualizaciones entre navegadores se realizan mediante **Observer y Server-Sent Events (SSE)**.

## Requisitos

- **JDK 25** (configurado en `pom.xml`).
- Navegador web moderno.
- Conexión a Internet para descargar dependencias Maven la primera vez, si no están almacenadas localmente.

El proyecto incluye **Maven Wrapper**, por lo que no es necesario instalar Maven por separado. No requiere configurar una base de datos.

## Cómo ejecutar

Abrir una terminal en la carpeta que contiene `pom.xml`.

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux o macOS:**

```bash
./mvnw spring-boot:run
```

Una vez iniciada la aplicación, abrir:

**http://localhost:8080/**

La ruta raíz redirige a la **Sala de Operaciones**. Para detener el servidor, presionar `Ctrl + C` en la terminal.

## Casos de uso

### CU01 — Sala de Operaciones

- Consultar batallas existentes y su estado: en preparación, en combate, ganada o perdida.
- Visualizar integridad de las flotas, cantidad de batallas, victorias, derrotas y porcentaje de éxito.
- Crear una batalla o ingresar a una existente.
- Recibir actualizaciones de las batallas mediante SSE.

### CU02 — Preparar Batalla

- Configurar lugar, dimensiones del océano, cantidades de barcos y táctica de la máquina.
- Posicionar los barcos de la flota humana de forma horizontal o vertical.
- Reiniciar las posiciones antes de iniciar el combate.
- Librar la batalla cuando se haya completado la preparación.

### CU03 — Librar Batalla

- Disparar sobre el océano enemigo y recibir el disparo de respuesta de la máquina.
- Consultar los resultados de la ronda, el historial de disparos y las bajas enemigas.
- Visualizar la victoria o derrota y, cuando corresponda, la flota enemiga revelada.
- Compartir las actualizaciones del combate entre navegadores mediante SSE.

## Tácticas de la máquina

- **Secuencial:** recorre las celdas siguiendo un orden predefinido.
- **Espiral:** recorre el océano mediante un recorrido en espiral.
- **Caza-Ataque:** busca objetivos y, al lograr impactos, intenta completar el hundimiento del barco.

Las tácticas utilizan el patrón **Strategy**.

## Arquitectura y patrones

| Concepto | Aplicación en el proyecto |
| --- | --- |
| **MVP (Passive View)** | Vistas HTML/JavaScript y presentadores por caso de uso. La comunicación usa `Command` y `Commands`. |
| **Experto** | Las responsabilidades del juego se distribuyen entre `Batalla`, `Oceano`, `Flota`, `Barco`, `Celda`, `Ronda` y otras clases del modelo. |
| **Fachada** | `Fachada` centraliza el acceso al sistema de batallas. |
| **State** | `EstadoPreparacion`, `EstadoCombate`, `EstadoGanada` y `EstadoPerdida` definen las operaciones admitidas según el estado de cada batalla. |
| **Strategy** | `TacticaSecuencial`, `TacticaEspiral` y `TacticaCazaAtaque` definen diferentes estrategias de disparo. |
| **Observer** | Los presentadores reciben notificaciones del modelo y actualizan las vistas mediante SSE. |

Los componentes `BattleShipBoard.js`, `CommandDispatcher.js` y `SSECommandDispatcher.js` corresponden a las bibliotecas proporcionadas para el curso.

## Estructura del proyecto

```text
src/
├── main/
│   ├── java/
│   │   ├── observador/                  # Observable y Observador
│   │   └── uy/edu/ort/batallanaval/
│   │       ├── config/                 # Configuración y excepciones HTTP
│   │       ├── modelo/                 # Entidades y reglas del juego
│   │       │   ├── estados/            # Patrón State
│   │       │   └── excepciones/
│   │       └── presentadores/          # MVP, comandos y SSE
│   └── resources/
│       ├── application.properties
│       └── static/
│           ├── index.html
│           ├── sala-operaciones.html
│           ├── batalla.html
│           ├── combate.html
│           ├── css/batalla-naval.css
│           ├── assets/puerto-naval.svg
│           ├── BattleShipBoard.js
│           ├── CommandDispatcher.js
│           └── SSECommandDispatcher.js
└── test/java/                         # Pruebas automatizadas existentes
```

## Datos de prueba

Al iniciar el servidor, `DatosPrueba` precarga los **cinco tipos de barco**, las **tres tácticas** y cuatro batallas de ejemplo: **Atlantico** (preparación), **Pacifico** (combate), **Indico** (ganada) y **Caribe** (perdida).

Los datos se mantienen **en memoria** durante la ejecución. Al reiniciar la aplicación, se vuelve a realizar la precarga inicial; las partidas creadas durante una ejecución no se guardan en una base de datos.

## Ejecutar pruebas

**Windows:**

```powershell
.\mvnw.cmd clean test
```

**Linux o macOS:**

```bash
./mvnw clean test
```

Este comando ejecuta las pruebas incluidas en `src/test`. Su ejecución correcta depende de contar con JDK 25 y las dependencias correspondientes; no se documenta aquí un resultado de pruebas no verificado.

## Documentación de entrega

La documentación del obligatorio se entrega por separado del código fuente e incluye:

- Diagrama conceptual de clases (`.asta`).
- Diagrama de diseño (`.asta`).
- PDF de portada, autoevaluación y declaración de uso de inteligencia artificial.

## Posibles mejoras

La configuración de tipos de barcos y tácticas se realiza actualmente mediante clases Java y su precarga. Una extensión futura podría permitir administrarlos mediante configuración externa o una interfaz específica.
