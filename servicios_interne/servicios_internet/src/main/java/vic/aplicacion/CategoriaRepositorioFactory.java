package vic.aplicacion;

import vic.infraestructura.CategoriaRepositorio;
import vic.infraestructura.CategoriaRepositorioTXT;
import vic.infraestructura.CategoriaRepositorioJSON;

public class CategoriaRepositorioFactory {

    public static CategoriaRepositorio get(String tipo, String nombreArchivo) {
        switch (tipo.trim().toUpperCase()) {
            case "TXT" -> { return new CategoriaRepositorioTXT(nombreArchivo); }
            case "JSON" -> { return new CategoriaRepositorioJSON(nombreArchivo); }
            default -> { throw new RuntimeException("Tipo de archivo no valido: " + tipo); }
        }
    }
}
