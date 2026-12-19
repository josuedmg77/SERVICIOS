package vic.aplicacion;

import vic.infraestructura.PagoRepositorio;
import vic.infraestructura.PagoRepositorioTXT;
import vic.infraestructura.PagoRepositorioJSON;

public class PagoRepositorioFactory {

    public static PagoRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new PagoRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new PagoRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }
}
