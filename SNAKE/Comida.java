import java.util.Random;

/**
 * Representa el objetivo o alimento en el mapa 2D que la serpiente debe recolectar.
 * Gestiona su propia reubicación aleatoria dentro de los límites del tablero.
 */
public class Comida extends EntidadVideojuego {
    private final Random random;

    /**
     * Constructor de la Comida.
     * @param x Coordenada X inicial.
     * @param y Coordenada Y inicial.
     */
    public Comida(int x, int y) {
        // Llamada al constructor padre: Nombre, X, Y, Ancho=1, Alto=1 (ocupa una casilla de la cuadrícula)
        super("Comida", x, y, 1, 1);
        this.random = new Random();
    }

    /**
     * Al ser un objeto estático, su estado ordinario no varía de forma autónoma 
     * en el ciclo básico, pero se mantiene la implementación obligatoria por herencia.
     */
    @Override
    public void actualizar() {
        // En un juego básico por consola, la comida se mantiene estática en su sitio
        // esperando ser consumida por la serpiente.
    }

    /**
     * Reposiciona la comida en una coordenada aleatoria de la cuadrícula simulada.
     * @param limiteX Ancho máximo del tablero (exclusivo).
     * @param limiteY Alto máximo del tablero (exclusivo).
     */
    public void reposicionar(int limiteX, int limiteY) {
        // Evitamos coordenadas negativas o fuera de rango
        this.x = random.nextInt(limiteX);
        this.y = random.nextInt(limiteY);
        System.out.println("[LOG - Comida] Nueva comida generada en la posición (" + this.x + ", " + this.y + ")");
    }
}
