# Activity Logger - Clínica

Aplicación de escritorio JavaFX para una clínica que registra en tiempo real las interacciones del usuario (clicks y pérdida de foco) y las muestra en la vista de Auditoría. Los logs se persisten en SQLite.

## Requisitos

- JDK 21
- Maven 3.9+
- macOS / Windows / Linux

## Stack

- Java 21
- JavaFX 21
- SQLite + JDBC
- Maven

## Estructura

```
src/main/java/com/activitylogger/
├── App.java
├── interceptor/
│   └── EventInterceptor.java
├── model/
│   ├── LogEntry.java
│   └── Patient.java
├── persistence/
│   └── DatabaseManager.java
├── service/
│   └── LogService.java
└── ui/
    └── MainController.java
src/main/resources/com/activitylogger/ui/
├── main.fxml
└── styles.css
```

## Configuración de Java 21 (macOS)

1. Instala JDK 21 (Temurin):
   - `brew install --cask temurin@21`
2. Exporta la versión activa:
   - `export JAVA_HOME=$(/usr/libexec/java_home -v 21)`
   - `export PATH="$JAVA_HOME/bin:$PATH"`
3. Verifica:
   - `java -version`
   - `mvn -v`

## Ejecutar la app

Desde la raíz del proyecto:

- `mvn javafx:run`

## Base de datos

- Se usa SQLite en el archivo `activity_logs.db` (se crea automáticamente en la raíz del proyecto).
- La tabla `logs` se crea al iniciar la app.
- Se cargan los últimos 100 logs al arrancar.

## Funcionalidades principales

- Módulos: Pacientes, Citas, Atención, Auditoría.
- Auditoría en tiempo real con `TableView`.
- Registro de eventos:
  - `CLICK` (MouseEvent)
  - `FOCUS_LOST` (texto completo al salir de un campo)
- Persistencia automática de logs.
- CRUD básico de pacientes en memoria (crear, editar, eliminar) con tabla en la vista Pacientes.

## Problemas comunes

**`release version 21 not supported`**
- Maven está usando JDK < 21. Revisa `JAVA_HOME` y repite los pasos de configuración.

## Comandos útiles

- Limpiar y compilar: `mvn clean compile`
- Ejecutar: `mvn javafx:run`
