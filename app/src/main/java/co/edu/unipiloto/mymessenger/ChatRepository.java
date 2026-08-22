package co.edu.unipiloto.mymessenger;

public class ChatRepository {

    // Un solo texto donde vamos "pegando" cada mensaje nuevo
    private static String historial = "";

    public static void agregarMensaje(String remitente, String texto) {
        if (texto == null) {
            texto = "";
        }

        if (!texto.equals("")) {
            historial = historial + remitente + ": " + texto + "\n";
        }
    }

    public static String obtenerHistorial() {
        return historial;
    }
}