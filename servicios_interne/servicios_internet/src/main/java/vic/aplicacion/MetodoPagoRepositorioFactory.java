package vic.aplicacion;

import vic.infraestructura.MetodoPagoRepositorio;
import vic.infraestructura.MetodoPagoRepositorioTXT;
import vic.infraestructura.MetodoPagoRepositorioJSON;

public class MetodoPagoRepositorioFactory {

    public static MetodoPagoRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new MetodoPagoRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new MetodoPagoRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }
}
