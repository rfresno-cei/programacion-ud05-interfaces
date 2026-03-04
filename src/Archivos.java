import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;

public class Archivos {
    public static void main(String[] args) {
        readFiles();
    }

    public static void createFolder() {
        File carpeta = new File("myfolder");
        if (!carpeta.exists()) {
            if (carpeta.mkdir()) {
                System.out.println("Carpeta creada");
            } else {
                System.out.println("Error");
            }
        } else {
            System.out.println("La carpeta ya existe");
        }
    }

    public static void createFile() {
        String texto = "Good morning world";
        try (FileOutputStream fos = new FileOutputStream("myfolder/myfile.txt")) {
            byte[] bytes = texto.getBytes();
            fos.write(bytes);
            System.out.println("Archivo creado");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void readFiles() {
        File carpeta = new File("myfolder");
        if (carpeta.exists() && carpeta.isDirectory()) {
            File[] files = carpeta.listFiles();
            for (File f : files) {
                if (f.isFile()) {
                    System.out.println(f.getPath());
                    try (FileInputStream fis = new FileInputStream("myfolder/" + f.getName())) {
                        int contenido;
                        while ((contenido = fis.read()) != -1) {
                            System.out.print((char) contenido);
                        }
                        System.out.println();
                    } catch (Exception e) {
                        System.out.println("Error");
                    }
                }
            }
        }
    }
}
