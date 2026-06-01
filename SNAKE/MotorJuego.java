import java.util.ArrayList;
import java.util.List;

/**
 * Clase cerebro encargada de controlar el bucle del juego, el estado global,
 * la detección de colisiones y el sistema de logros.
 */
public class MotorJuego {
    
    // Enumerado para controlar los estados del juego de forma segura
    public enum EstadoJuego {
        MENU, JUGANDO, PAUSA, GAME_OVER
    }

    private EstadoJuego estadoActual;
    private final List<EntidadVideojuego> entidades;
    private int puntuacion;
    
    // Dimensiones de la cuadrícula de juego (Evitamos Magic Numbers)
    public static final int LIMITE_X = 20;
    public static final int LIMITE_Y = 20;

    // Flags para el control del sistema de logros
    private boolean logroPrimerBocado;
    private boolean logroSerpienteHierro;

    /**
     * Inicializa el motor de juego en estado de menú con una lista vacía de entidades.
     */
    public MotorJuego() {
        this.estadoActual = EstadoJuego.MENU;
        this.entidades = new ArrayList<>();
        this.puntuacion = 0;
        this.logroPrimerBocado = false;
        this.logroSerpienteHierro = false;
    }

    /**
     * Cambia el estado del motor para iniciar una nueva partida limpia.
     */
    public void iniciarPartida() {
        if (this.estadoActual == EstadoJuego.JUGANDO) {
            System.out.println("[SISTEMA] Ya hay una partida en curso.");
            return;
        }
        
        System.out.println("\n=== ¡INICIANDO NUEVA PARTIDA DE SNAKE ===");
        this.entidades.clear();
        this.puntuacion = 0;
        
        // Spawneamos las entidades iniciales (Serpiente en el centro, comida arriba)
        this.entidades.add(new Serpiente(10, 10));
        this.entidades.add(new Comida(10, 5));
        
        this.estadoActual = EstadoJuego.JUGANDO;
    }

    /**
     * Altera el estado del juego entre Pausa y Jugando.
     */
    public void pausarReanudar() {
        if (this.estadoActual == EstadoJuego.JUGANDO) {
            this.estadoActual = EstadoJuego.PAUSA;
            System.out.println("[SISTEMA] Juego PAUSADO.");
        } else if (this.estadoActual == EstadoJuego.PAUSA) {
            this.estadoActual = EstadoJuego.JUGANDO;
            System.out.println("[SISTEMA] Juego REANUDADO.");
        }
    }

    /**
     * Simulación del Game Loop. Recorre y actualiza las entidades si el juego está activo.
     */
    public void actualizar() {
        if (this.estadoActual != EstadoJuego.JUGANDO) {
            System.out.println("[SISTEMA] El juego no está activo. Estado actual: " + this.estadoActual);
            return;
        }

        System.out.println("\n--- [CICLO DE ACTUALIZACIÓN] ---");
        
        // Actualizar el estado físico y espacial de cada entidad
        for (EntidadVideojuego entidad : entidades) {
            entidad.actualizar();
        }

        // Ejecutar las lógicas de físicas avanzadas exigidas
        verificarColisiones();
        verificarLogros();
    }

    /**
     * FUNCIONALIDAD AVANZADA 1: Detector de colisiones simple.
     * Verifica matemáticamente si la cabeza de la serpiente colisiona con la comida o los límites.
     */
	// Lógica avanzada: Detector de colisiones
    private void verificarColisiones() {
        Serpiente serpiente = null;
        Comida comida = null;

        // Identificar las entidades en la lista
        for (EntidadVideojuego e : entidades) {
            if (e instanceof Serpiente) serpiente = (Serpiente) e;
            if (e instanceof Comida) comida = (Comida) e;
        }

        if (serpiente == null || comida == null) return;

        // 1. Colisión Cabeza con Límites del Tablero (Game Over)
        if (serpiente.getX() < 0 || serpiente.getX() >= LIMITE_X ||
            serpiente.getY() < 0 || serpiente.getY() >= LIMITE_Y) {
            System.out.println("[COLISIÓN] ¡La serpiente se estrelló contra la pared!");
            forzarGameOver();
            return;
        }

        // 2. Colisión Cabeza con Comida (AABB simple para cuadrícula 1x1)
        if (serpiente.getX() == comida.getX() && serpiente.getY() == comida.getY()) {
            System.out.println("[COLISIÓN] ¡Ñam! La serpiente ha comido.");
            this.puntuacion += 10;
            serpiente.crecer();
            comida.reposicionar(LIMITE_X, LIMITE_Y);
        }
    }

    /**
     * FUNCIONALIDAD AVANZADA 2: Sistema de logros.
     * Evalúa las estadísticas de la partida en tiempo real y dispara eventos.
     */
    private void verificarLogros() {
        if (!logroPrimerBocado && this.puntuacion >= 10) {
            this.logroPrimerBocado = true;
            System.out.println("🏆 [LOGRO DESBLOQUEADO] -> 'Primer bocado': Has comido tu primera manzana.");
        }
        if (!logroSerpienteHierro && this.puntuacion >= 30) {
            this.logroSerpienteHierro = true;
            System.out.println("🏆 [LOGRO DESBLOQUEADO] -> 'Serpiente de Hierro': Has alcanzado los 30 puntos.");
        }
    }

    /**
     * Fuerza el fin de la partida actual.
     */
    public void forzarGameOver() {
        this.estadoActual = EstadoJuego.GAME_OVER;
        System.out.println("💀 === GAME OVER === 💀");
        System.out.println("Puntuación Final: " + this.puntuacion + " puntos.");
    }

    /**
     * Permite inyectar entidades manualmente (útil para pruebas).
     */
    public void agregarEntidad(EntidadVideojuego e) {
        this.entidades.add(e);
    }

    // ==========================================
    // GETTERS Y SETTERS
    // ==========================================
    public EstadoJuego getEstadoActual() {
        return estadoActual;
    }

    public List<EntidadVideojuego> getEntidades() {
        return entidades;
    }

    public int getPuntuacion() {
        return puntuacion;
    }
}