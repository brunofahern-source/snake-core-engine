import java.util.ArrayList;
import java.util.List;

/**
 * Representa a la serpiente del juego. Gestiona su cuerpo articulado,
 * su dirección de movimiento y las restricciones de giro de 180 grados.
 */
public class Serpiente extends EntidadVideojuego {
    private String direccionActual;
    private final List<int[]> cuerpo; // Lista de posiciones [x, y] que forman el cuerpo

    // Constantes para evitar cadenas mágicas (Magic Strings)
    public static final String DIR_ARRIBA = "ARRIBA";
    public static final String DIR_ABAJO = "ABAJO";
    public static final String DIR_IZQUIERDA = "IZQUIERDA";
    public static final String DIR_DERECHA = "DERECHA";

    /**
     * Constructor de la Serpiente.
     * @param x Coordenada X inicial de la cabeza.
     * @param y Coordenada Y inicial de la cabeza.
     */
    public Serpiente(int x, int y) {
        // Llamada al constructor padre: Nombre, X, Y, Ancho=1, Alto=1 (ocupa una casilla)
        super("Serpiente", x, y, 1, 1);
        this.direccionActual = DIR_DERECHA; // Dirección inicial por defecto
        this.cuerpo = new ArrayList<>();
        
        // El cuerpo inicialmente tiene un segmento (la cabeza)
        this.cuerpo.add(new int[]{x, y});
    }

    /**
     * Actualiza la posición de la serpiente simulando el avance por la cuadrícula.
     */
    @Override
    public void actualizar() {
        if (!activo) return;

        // 1. Calcular la nueva posición de la cabeza basándonos en la dirección
        int nuevoX = this.x;
        int nuevoY = this.y;

        switch (direccionActual) {
            case DIR_ARRIBA:    nuevoY--; break;
            case DIR_ABAJO:     nuevoY++; break;
            case DIR_IZQUIERDA: nuevoX--; break;
            case DIR_DERECHA:   nuevoX++; break;
        }

        // 2. Mover el cuerpo: cada segmento sigue al anterior de atrás hacia adelante
        for (int i = cuerpo.size() - 1; i > 0; i--) {
            cuerpo.set(i, cuerpo.get(i - 1));
        }

        // 3. Actualizar la cabeza en la lista del cuerpo y en las coordenadas heredadas
        this.x = nuevoX;
        this.y = nuevoY;
        cuerpo.set(0, new int[]{this.x, this.y});
        
        System.out.println("[LOG - Serpiente] Cabeza movida a la posición (" + this.x + ", " + this.y + ")");
    }

    /**
     * Modifica la dirección de la serpiente impidiendo giros directos de 180 grados.
     * @param nuevaDireccion Dirección a la que se intenta girar.
     */
    public void cambiarDireccion(String nuevaDireccion) {
        if ((nuevaDireccion.equals(DIR_ARRIBA) && !direccionActual.equals(DIR_ABAJO)) ||
            (nuevaDireccion.equals(DIR_ABAJO) && !direccionActual.equals(DIR_ARRIBA)) ||
            (nuevaDireccion.equals(DIR_IZQUIERDA) && !direccionActual.equals(DIR_DERECHA)) ||
            (nuevaDireccion.equals(DIR_DERECHA) && !direccionActual.equals(DIR_IZQUIERDA))) {
            
            this.direccionActual = nuevaDireccion;
        }
    }

    /**
     * Incrementa el tamaño de la serpiente duplicando el último elemento de su cola.
     */
    public void crecer() {
        int[] ultimaParte = cuerpo.get(cuerpo.size() - 1);
        cuerpo.add(new int[]{ultimaParte[0], ultimaParte[1]});
        System.out.println("[LOG - Serpiente] ¡La serpiente ha crecido! Longitud actual: " + cuerpo.size());
    }

    // Getters necesarios para la lógica de colisiones
    public List<int[]> getCuerpo() {
        return cuerpo;
    }

    public String getDireccionActual() {
        return direccionActual;
    }
}