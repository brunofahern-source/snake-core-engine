/**
 * Clase encargada de simular la recepción y procesamiento de comandos de entrada del jugador.
 * Traduce cadenas de texto ("ARRIBA", "PAUSAR", etc.) en acciones sobre el Motor de Juego.
 */
public class GestorEntradas {
    private final MotorJuego motor;

    // Constantes de comandos para evitar Magic Strings
    public static final String CMD_INICIAR = "INICIAR";
    public static final String CMD_PAUSAR = "PAUSAR";
    public static final String CMD_ARRIBA = "ARRIBA";
    public static final String CMD_ABAJO = "ABAJO";
    public static final String CMD_IZQUIERDA = "IZQUIERDA";
    public static final String CMD_DERECHA = "DERECHA";

    /**
     * Construye el gestor vinculándolo a una instancia del motor de juego.
     * @param motor El motor de juego que recibirá las órdenes de control.
     */
    public GestorEntradas(MotorJuego motor) {
        this.motor = motor;
    }

    /**
     * Procesa un comando simulado en formato de texto y desencadena la acción correspondiente.
     * @param comando Cadena de texto con la instrucción (ej. "ARRIBA", "PAUSAR").
     */
    public void procesarComando(String comando) {
        if (comando == null || comando.trim().isEmpty()) {
            System.out.println("[INPUT] Comando vacío o inválido.");
            return;
        }

        String comandoNormalizado = comando.trim().toUpperCase();
        System.out.println("[INPUT] Comando recibido de la interfaz: \"" + comandoNormalizado + "\"");

        // 1. Control de flujo de estados del juego
        if (comandoNormalizado.equals(CMD_INICIAR)) {
            motor.iniciarPartida();
            return;
        }
        if (comandoNormalizado.equals(CMD_PAUSAR)) {
            motor.pausarReanudar();
            return;
        }

        // 2. Control de movimiento de la serpiente (solo si el juego está activo)
        if (motor.getEstadoActual() == MotorJuego.EstadoJuego.JUGANDO) {
            Serpiente serpiente = buscarSerpiente();
            if (serpiente != null) {
                switch (comandoNormalizado) {
                    case CMD_ARRIBA:
                    case CMD_ABAJO:
                    case CMD_IZQUIERDA:
                    case CMD_DERECHA:
                        serpiente.cambiarDireccion(comandoNormalizado);
                        break;
                    default:
                        System.out.println("[INPUT - ALERTA] Comando '" + comandoNormalizado + "' no reconocido en este estado.");
                        break;
                }
            }
        } else {
            System.out.println("[INPUT - INFO] Comando '" + comandoNormalizado + "' ignorado. El juego no está en marcha.");
        }
    }

    /**
     * Método auxiliar privado para localizar la entidad Serpiente dentro de la lista del motor.
     */
    private Serpiente buscarSerpiente() {
        for (EntidadVideojuego entidad : motor.getEntidades()) {
            if (entidad instanceof Serpiente) {
                return (Serpiente) entidad;
            }
        }
        return null;
    }
}
