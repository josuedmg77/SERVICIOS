package SV;

import com.google.gson.Gson;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class App {
    public static void main(String[] args) {
        try (InputStream is = App.class.getResourceAsStream("/servicios.json");
             Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {

            Gson gson = new Gson();
            Servicio[] servicios = gson.fromJson(reader, Servicio[].class);

            for (Servicio s : servicios) {
                System.out.println(s);
            }

        } catch (Exception e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
