/**
 * Clase abstracta que representa cualquier objeto o elemento dentro del plano 2D del videojuego.
 * Define las propiedades espaciales básicas, dimensiones y estado de activación.
 */
public abstract class EntidadVideojuego {
    // Propiedades protegidas para que las clases hijas (Serpiente, Comida) puedan acceder a ellas
    protected int x;
    protected int y;
    protected final int width;
    protected final int height;
    protected final String nombre;
    protected boolean activo;

    /**
     * Constructor base para cualquier entidad del videojuego.
     * * @param nombre Nombre identificativo del tipo de entidad.
     * @param x      Coordenada inicial en el eje X.
     * @param y      Coordenada inicial en el eje Y.
     * @param width  Ancho de la entidad (tamaño de colisión).
     * @param height Alto de la entidad (tamaño de colisión).
     */
    public EntidadVideojuego(String nombre, int x, int y, int width, int height) {
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.activo = true; // Por defecto, toda entidad nace activa en el juego
    }

    /**
     * Método abstracto que obligará a cada entidad a definir su propio comportamiento 
     * en cada ciclo de actualización del motor de juego.
     */
    public abstract void actualizar();

    // ==========================================
    // GETTERS Y SETTERS (Encapsulamiento estricto)
    // ==========================================

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}