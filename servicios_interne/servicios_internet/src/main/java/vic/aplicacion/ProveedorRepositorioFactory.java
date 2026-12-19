package vic.aplicacion;

import vic.infraestructura.ProveedorRepositorio;
import vic.infraestructura.ProveedorRepositorioTXT;
import vic.infraestructura.ProveedorRepositorioJSON;

public class ProveedorRepositorioFactory {

    public static ProveedorRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new ProveedorRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new ProveedorRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }
}
