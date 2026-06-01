# Final Entornos - Motor de Videojuego 2D

Este proyecto simula un motor básico para un videojuego en 2D, orientado a un juego de naves espaciales. El motor gestiona el estado del juego, las entidades y las interacciones del jugador a través de una interfaz de consola.

## Arquitectura del Software

El motor de videojuego está compuesto por las siguientes clases:

- **Main**: Clase conductora que simula las entradas del usuario y el bucle de juego por consola. Inicializa el motor del juego y gestiona las transiciones de estado del juego.
  
- **MotorJuego**: Clase central que controla el estado general del juego (Menú, Jugando, Pausa, Game Over) y mantiene una colección de entidades del juego. Incluye métodos para actualizar el estado del juego, gestionar entidades y manejar colisiones.

- **EntidadVideojuego**: Representa las entidades del juego (Jugador, Enemigos, Obstáculos, Premios). Incluye propiedades para coordenadas (x, y), tamaño (ancho, alto), nombre/tipo, estado (vida o energía) y métodos para actualizar el estado de la entidad y verificar colisiones.

- **EstadoMotor**: Enum que define los diferentes estados del motor del juego, como MENU, JUGANDO, PAUSA y GAME_OVER.

- **GestorEntradas**: Clase encargada de procesar comandos simulados del jugador (ej. "ARRIBA", "ACCION", "RECIBIR_DANIO") y gestionar las estadísticas del juego.

## Diagrama de Clases UML

```mermaid
classDiagram
    class Main {
        +main(String[] args)
    }
    class MotorJuego {
        -EstadoMotor estadoActual
        -List<EntidadVideojuego> entidades
        -EntidadVideojuego jugador
        -int puntuacion
        +cambiarEstado(EstadoMotor nuevoEstado)
        +registrarJugador(EntidadVideojuego jugador)
        +agregarEntidad(EntidadVideojuego entidad)
        +eliminarEntidad(EntidadVideojuego entidad)
        +actualizar()
    }
    class EntidadVideojuego {
        -int x
        -int y
        -int w
        -int h
        -String nombre
        -String tipo
        -int vida
        +actualizar()
        +colisionaCon(EntidadVideojuego entidad)
        +recibirDanio(int danio)
    }
    class EstadoMotor {
        <<enumeration>>
        MENU
        JUGANDO
        PAUSA
        GAME_OVER
    }
    class GestorEntradas {
        +procesarComando(String comando)
    }

    Main --> MotorJuego
    MotorJuego --> EntidadVideojuego
    MotorJuego --> EstadoMotor
    MotorJuego --> GestorEntradas
```

## Diagrama de Casos de Uso UML

```mermaid
usecaseDiagram
    actor Jugador
    Jugador --> (Iniciar Partida)
    Jugador --> (Pausar Juego)
    Jugador --> (Reanudar Juego)
    Jugador --> (Forzar Game Over)
```

## Especificación de Casos de Uso

### CU-01 Iniciar Partida
- **Objetivo**: Comenzar una nueva partida.
- **Actor Principal**: Jugador.
- **Precondiciones**: El motor del juego está en estado MENU.
- **Flujo Principal**:
  1. El jugador selecciona "Iniciar Partida".
  2. El motor cambia su estado a JUGANDO.
  3. Se inicializan las entidades del juego.
- **Flujos Alternativos**: Si ya hay una partida en curso, se muestra un mensaje de error.
- **Postcondiciones**: El motor del juego está en estado JUGANDO.
- **Reglas de Negocio**: No se puede iniciar si ya hay una partida en curso.

### CU-02 Pausar Juego
- **Objetivo**: Pausar la partida actual.
- **Actor Principal**: Jugador.
- **Precondiciones**: El motor del juego está en estado JUGANDO.
- **Flujo Principal**:
  1. El jugador selecciona "Pausar".
  2. El motor cambia su estado a PAUSA.
- **Flujos Alternativos**: Si el juego ya está en PAUSA, se muestra un mensaje indicando que ya está pausado.
- **Postcondiciones**: El motor del juego está en estado PAUSA.
- **Reglas de Negocio**: No se puede pausar si no hay una partida en curso.

## Bitácora del Uso de Inteligencia Artificial

- **Herramienta utilizada**: ChatGPT.
- **Rol asignado**: Asistente para la generación de código y documentación.
  
### Muestra de Prompts
1. "Ayúdame a implementar la lógica de colisiones en un motor de juego en Java."
2. "Genera un diagrama de clases UML para un motor de videojuego 2D."

### Control de Errores de la IA
Un error que la IA cometió fue sugerir la creación de una clase adicional para la gestión de puntuaciones, lo cual no era necesario. Le pedí que simplificara la estructura y se centrara en las clases requeridas.

### Reflexión Crítica
El uso de IA para programar este motor fue beneficioso para acelerar el proceso de desarrollo, pero también presentó desafíos, como la necesidad de revisar y corregir errores de lógica. La presión de tiempo puede llevar a decisiones apresuradas, por lo que es crucial mantener un enfoque crítico y reflexivo durante el desarrollo.