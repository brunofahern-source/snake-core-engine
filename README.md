# 🐍 Snake Core Engine

## 1. Temática Elegida

**Snake Core Engine** es una simulación orientada a objetos del núcleo lógico del clásico videojuego **Snake**. El proyecto no implementa una interfaz gráfica, sino que se centra en modelar los componentes internos del juego, incluyendo la gestión de estados, el movimiento de la serpiente, la detección de colisiones, el sistema de puntuación y el desbloqueo de logros.

El objetivo es demostrar la aplicación de los principios de Programación Orientada a Objetos (POO), encapsulamiento, herencia, polimorfismo y modularidad mediante una arquitectura limpia y escalable.

---

# 2. Arquitectura del Software

El sistema está diseñado siguiendo una arquitectura basada en responsabilidades claramente separadas.

## EntidadVideojuego

Clase abstracta que representa cualquier elemento existente dentro del mundo del juego.

### Responsabilidades

- Gestionar posición y dimensiones.
- Mantener el estado activo/inactivo.
- Definir el comportamiento común de actualización.

### Justificación

Permite reutilizar atributos y comportamientos comunes mediante herencia, evitando duplicación de código.

---

## Serpiente

Representa al personaje principal del juego.

### Responsabilidades

- Gestionar el movimiento.
- Controlar la dirección actual.
- Gestionar el crecimiento del cuerpo.
- Evitar giros de 180 grados.

### Justificación

Centraliza toda la lógica asociada al jugador y al comportamiento dinámico de la serpiente.

---

## Comida

Representa los objetos consumibles del juego.

### Responsabilidades

- Mantener su posición.
- Generar nuevas ubicaciones aleatorias cuando es consumida.

### Justificación

Permite encapsular la lógica relacionada con la generación y reposicionamiento de alimentos.

---

## MotorJuego

Es el núcleo principal del sistema.

### Responsabilidades

- Gestionar estados del juego.
- Ejecutar el ciclo de actualización.
- Detectar colisiones.
- Gestionar puntuación.
- Administrar logros.
- Controlar el Game Over.

### Justificación

Aplica el patrón de controlador central, concentrando la lógica global del videojuego.

---

## GestorEntradas

Interpreta las órdenes del jugador.

### Responsabilidades

- Procesar comandos.
- Traducir entradas en acciones.
- Comunicar las órdenes al Motor de Juego.

### Justificación

Desacopla la lógica de entrada del resto del sistema.

---

## Main

Punto de entrada de la aplicación.

### Responsabilidades

- Crear los componentes principales.
- Simular una partida.
- Ejecutar pruebas funcionales.

### Justificación

Permite probar el motor lógico sin necesidad de una interfaz gráfica.

---

# 3. Diagrama de Clases UML

```mermaid
classDiagram

class EntidadVideojuego {
    # int x
    # int y
    # int width
    # int height
    # String nombre
    # boolean activo

    +actualizar()
    +getX()
    +setX(int)
    +getY()
    +setY(int)
    +getNombre()
    +isActivo()
}

class Serpiente {
    -String direccionActual
    -List<int[]> cuerpo

    +actualizar()
    +cambiarDireccion(String)
    +crecer()
    +getCuerpo()
    +getDireccionActual()
}

class Comida {
    -Random random

    +actualizar()
    +reposicionar(int,int)
}

class MotorJuego {
    -EstadoJuego estadoActual
    -List<EntidadVideojuego> entidades
    -int puntuacion
    -boolean logroPrimerBocado
    -boolean logroSerpienteHierro

    +iniciarPartida()
    +pausarReanudar()
    +actualizar()
    +forzarGameOver()
    +agregarEntidad(EntidadVideojuego)
    +getEstadoActual()
    +getEntidades()
    +getPuntuacion()
}

class GestorEntradas {
    -MotorJuego motor

    +procesarComando(String)
}

class Main {
    +main(String[])
}

EntidadVideojuego <|-- Serpiente
EntidadVideojuego <|-- Comida

MotorJuego "1" o-- "*" EntidadVideojuego
GestorEntradas --> MotorJuego
Main --> MotorJuego
Main --> GestorEntradas
```

---

# 4. Diagrama de Casos de Uso UML

```mermaid
flowchart LR

Jugador([Jugador])

UC1((Iniciar Partida))
UC2((Mover Serpiente))
UC3((Pausar/Reanudar Juego))
UC4((Consumir Comida))
UC5((Obtener Logros))
UC6((Finalizar Partida))

Jugador --> UC1
Jugador --> UC2
Jugador --> UC3

UC2 --> UC4
UC4 --> UC5
UC4 --> UC6
```

---

# 5. Especificación de Casos de Uso

## Caso de Uso CU-01 Iniciar Partida

| Campo | Descripción |
|---------|-------------|
| **Nombre** | CU-01 Iniciar Partida |
| **Objetivo** | Comenzar una nueva partida de Snake. |
| **Actor Principal** | Jugador |
| **Precondiciones** | El sistema debe encontrarse en estado MENU o GAME_OVER. |
| **Flujo Principal** | 1. El jugador selecciona "Iniciar".<br>2. El GestorEntradas recibe el comando INICIAR.<br>3. El MotorJuego ejecuta iniciarPartida().<br>4. Se reinicia la puntuación.<br>5. Se crean la serpiente y la comida.<br>6. El estado cambia a JUGANDO. |
| **Flujos Alternativos** | Si ya existe una partida en curso, el sistema muestra el mensaje "Ya hay una partida en curso". |
| **Postcondiciones** | El juego queda preparado y ejecutándose en estado JUGANDO. |
| **Reglas de Negocio** | No puede iniciarse una nueva partida mientras exista otra activa. |

---

## Caso de Uso CU-02 Consumir Comida

| Campo | Descripción |
|---------|-------------|
| **Nombre** | CU-02 Consumir Comida |
| **Objetivo** | Incrementar la puntuación y el tamaño de la serpiente al consumir alimento. |
| **Actor Principal** | Jugador |
| **Precondiciones** | La partida debe encontrarse en estado JUGANDO y la serpiente debe colisionar con una comida. |
| **Flujo Principal** | 1. La serpiente avanza por el tablero.<br>2. El MotorJuego verifica colisiones.<br>3. Se detecta coincidencia entre la posición de la serpiente y la comida.<br>4. Se incrementa la puntuación en 10 puntos.<br>5. La serpiente crece.<br>6. La comida se reposiciona aleatoriamente.<br>7. Se comprueba el sistema de logros. |
| **Flujos Alternativos** | Si no existe colisión, la partida continúa normalmente sin cambios en la puntuación. |
| **Postcondiciones** | La serpiente aumenta de tamaño, la puntuación se actualiza y aparece una nueva comida. |
| **Reglas de Negocio** | Cada comida consumida suma exactamente 10 puntos. Los logros se desbloquean automáticamente al alcanzar determinadas puntuaciones. |

---

# 6. Bitácora del Uso de Inteligencia Artificial

## Herramientas utilizadas y rol asignado

Durante el desarrollo de este proyecto se utilizaron herramientas de Inteligencia Artificial como apoyo para la generación de código, diseño de la arquitectura y elaboración de la documentación.

### Herramientas empleadas

#### ChatGPT

- Generación de clases Java.
- Diseño de la arquitectura orientada a objetos.
- Creación de diagramas UML en Mermaid.
- Redacción del archivo README.md.
- Resolución de dudas relacionadas con Git y GitHub.

#### Google Gemini

- Generación de propuestas iniciales de código.
- Asistencia en la organización del repositorio.
- Sugerencias para la documentación del proyecto.

### Nivel de uso

El código fuente del proyecto fue generado íntegramente con asistencia de IA, siendo posteriormente revisado, adaptado y corregido cuando fue necesario para cumplir los requisitos de la práctica.

---

## Muestra de Prompts Utilizados

### Prompt 1

```text
crea la primera clase de java
```

**Objetivo:** Generar la estructura inicial del proyecto y comenzar la implementación de las clases principales.

---

### Prompt 2

```text
crea el archivo readme.md con todo
```

**Objetivo:** Generar la documentación completa del proyecto incluyendo explicación de la arquitectura, diagramas UML y casos de uso.

---

### Prompt 3

```text
Crea un repositorio público en GitHub.
Trabaja con la siguiente estructura de ramas, puede haber variantes de ramas features y commits por rama:

main: Solo para el código definitivo y la documentación final terminada.
develop: Rama integradora donde se fusionarán los avances.
feature/motor-core: Para la estructura base de clases.
feature/avanzadas: Para las 2 funcionalidades premium elegidas.
feature/documentacion: Para redactar el README.md.

cuantas ramas hemos hecho
```

**Objetivo:** Solicitar orientación para organizar correctamente el flujo de trabajo utilizando Git Flow y las ramas exigidas en la práctica.

---

## Control de Errores de la IA

Aunque las herramientas de IA aceleraron considerablemente el desarrollo, también cometieron errores que tuvieron que ser detectados y corregidos.

### Error 1: Gestión incorrecta de ramas

Tras generar las clases iniciales del proyecto, Gemini no explicó correctamente cómo debían realizarse los merges entre las ramas del repositorio.

#### Consecuencias

- La estrategia de integración no seguía exactamente la estructura requerida.
- Fue necesario crear modificaciones adicionales en distintas ramas.
- Hubo que reorganizar parte del flujo de trabajo manualmente para respetar la jerarquía establecida.

#### Corrección aplicada

- Se revisó manualmente la estrategia de ramas.
- Se realizaron merges adicionales para reconstruir el flujo correcto.
- Se verificó que el resultado final quedara integrado en `develop` y posteriormente en `main`.

---

### Error 2: Generación incompleta del README

Gemini generó inicialmente una documentación que no cumplía completamente todos los requisitos exigidos por la práctica.

#### Problemas detectados

- Faltaban algunos apartados obligatorios.
- Los diagramas UML no reflejaban correctamente toda la arquitectura.
- No se incluía una explicación suficientemente detallada de las clases.

#### Corrección aplicada

- Se revisó el README manualmente.
- Se solicitaron nuevas versiones mediante prompts adicionales.
- Finalmente se completó y adaptó la documentación para cumplir todos los requisitos de la actividad.

---

## Reflexión Crítica

### Ventajas observadas

- Generación rápida de clases y métodos.
- Ayuda para diseñar arquitecturas orientadas a objetos.
- Creación automática de diagramas UML.
- Redacción ágil de documentación técnica.
- Resolución de dudas relacionadas con Java y Git.

### Riesgos y limitaciones detectados

- La IA puede interpretar incorrectamente los requisitos.
- Las respuestas no siempre respetan las restricciones académicas del ejercicio.
- Puede proponer estructuras excesivamente complejas o innecesarias.
- La gestión de Git y ramas puede contener errores conceptuales que requieren revisión humana.
- La documentación generada automáticamente suele necesitar validación y correcciones.

### Conclusión

La IA fue una herramienta muy útil para acelerar el desarrollo de este motor de juego, especialmente bajo presión de tiempo. Sin embargo, el resultado final requirió supervisión constante, validación manual y corrección de errores para garantizar que tanto el código como la documentación cumplieran exactamente con las especificaciones de la práctica. La experiencia demuestra que la IA es un asistente potente, pero no sustituye la revisión crítica y la toma de decisiones por parte del desarrollador.