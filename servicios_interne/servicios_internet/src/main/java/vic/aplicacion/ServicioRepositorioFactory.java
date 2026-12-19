package vic.aplicacion;

import vic.infraestructura.ServicioRepositorio;
import vic.infraestructura.ServicioRepositorioTXT;
import vic.infraestructura.ServicioRepositorioJSON;

public class ServicioRepositorioFactory {

    public static ServicioRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new ServicioRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new ServicioRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }
}
