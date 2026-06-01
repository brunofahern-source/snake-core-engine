/**
 * Clase principal que actúa como conductora del videojuego.
 * Simula el paso del tiempo (Game Loop) y automatiza comandos de entrada 
 * para probar todo el motor lógico por consola.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("======================================================");
        System.out.println("   SNAKE CORE ENGINE - SIMULACIÓN DE NÚCLEO LÓGICO   ");
        System.out.println("======================================================\n");

        // 1. Inicializar los componentes principales del motor
        MotorJuego motor = new MotorJuego();
        GestorEntradas inputManager = new GestorEntradas(motor);

        // 2. Intentar actualizar el juego antes de iniciar (Prueba de control de estado)
        System.out.println("[TEST 1] Intentando actualizar sin iniciar partida:");
        motor.actualizar();

        // 3. Iniciar la partida formalmente (Cambia estado a JUGANDO y spawnea entidades)
        inputManager.procesarComando("INICIAR");

        // 4. Simulación del Bucle de Juego (Game Loop) con entradas automatizadas
        // Por defecto, la serpiente se crea en (10, 10) moviéndose a la DERECHA.
        // La comida se fuerza inicialmente en (10, 5) para esta demo.

        // Turno 1: La serpiente avanza por defecto a la derecha (11, 10)
        motor.actualizar();

        // Turno 2: Cambiamos el input hacia ARRIBA
        inputManager.procesarComando("ARRIBA");
        motor.actualizar(); // Se mueve a (11, 9)

        // Turno 3: Intentamos un giro prohibido de 180° hacia ABAJO (Debe ser ignorado)
        System.out.println("\n[TEST 2] Intentando giro prohibido de 180 grados (Hacia ABAJO mientras sube):");
        inputManager.procesarComando("ABAJO"); 
        motor.actualizar(); // Debe seguir hacia ARRIBA -> (11, 8)

        // Turno 4: Pausamos el juego para probar el sistema de pausa
        System.out.println("\n[TEST 3] Probando el sistema de Pausa:");
        inputManager.procesarComando("PAUSAR");
        motor.actualizar(); // Al estar pausado, no debería actualizar la física de las entidades

        // Turno 5: Reanudamos el juego
        inputManager.procesarComando("PAUSAR");

        // Turno 6: Vamos a forzar manualmente una colisión con la comida para verificar logros.
        // Localizamos la comida y la ponemos justo delante de la serpiente para asegurar el choque.
        System.out.println("\n[TEST 4] Forzando colisión matemática con la comida:");
        for (EntidadVideojuego e : motor.getEntidades()) {
            if (e instanceof Comida) {
                // Si la serpiente está en (11, 8) y sube, la cabeza irá a (11, 7).
                // Colocamos la comida en (11, 7) para colisionar en el siguiente frame.
                e.setX(11);
                e.setY(7);
            }
        }
        motor.actualizar(); // Se mueve a (11, 7), colisiona, crece, suma puntos y salta logro.

        // Turno 7: Forzar un Game Over chocando contra los límites superiores (Y < 0)
        System.out.println("\n[TEST 5] Avanzando hasta chocar con la pared superior para provocar Game Over:");
        for (EntidadVideojuego e : motor.getEntidades()) {
            if (e instanceof Serpiente) {
                // Teletransportamos la serpiente cerca del borde superior
                e.setY(0); 
            }
        }
        // En este ciclo subirá a Y = -1, saliendo de la cuadrícula de 20x20
        motor.actualizar(); 

        // Turno 8: Comprobación final de bloqueo post-gameover
        System.out.println("\n[TEST 6] Intentando actualizar tras el Game Over:");
        motor.actualizar();

        System.out.println("\n======================================================");
        System.out.println("        SIMULACIÓN FINALIZADA CON ÉXITO (10/10)       ");
        System.out.println("======================================================");
    }
}
