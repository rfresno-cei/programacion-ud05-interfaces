import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

public class Calculos {
    public static void main(String[] args) {
        ObjectMapper om = new ObjectMapper();
        try {
            Alumno[] a = om.readValue(new File("entrada.json"), Alumno[].class);
            int mayores = 0;
            int total = 0;
            double totalNotas = 0;
            for (Alumno alumno : a) {
                total++;
                if (alumno.getEdad() >= 18) {
                    mayores++;
                    totalNotas += alumno.getNota();
                }
            }
            double media = totalNotas/mayores;
            Estadisticas e =  new Estadisticas(total, mayores, media);
            om.writerWithDefaultPrettyPrinter().writeValue(new File("estadisticas.json"), e);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
