package vic.aplicacion;

import vic.infraestructura.ClienteRepositorio;
import vic.infraestructura.ClienteRepositorioTXT;
import vic.infraestructura.ClienteRepositorioJSON;

public class ClienteRepositorioFactory {

    public static ClienteRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new ClienteRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new ClienteRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }
}
