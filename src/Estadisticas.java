public class Estadisticas {
    private int totalAlumnos;
    private int mayoresEdad;
    private double notaMedia;

    public Estadisticas(int totalAlumnos, int mayoresEdad, double notaMedia) {
        this.totalAlumnos = totalAlumnos;
        this.mayoresEdad = mayoresEdad;
        this.notaMedia = notaMedia;
    }

    public Estadisticas() {
    }

    public int getTotalAlumnos() {
        return totalAlumnos;
    }

    public void setTotalAlumnos(int totalAlumnos) {
        this.totalAlumnos = totalAlumnos;
    }

    public int getMayoresEdad() {
        return mayoresEdad;
    }

    public void setMayoresEdad(int mayoresEdad) {
        this.mayoresEdad = mayoresEdad;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public void setNotaMedia(double notaMedia) {
        this.notaMedia = notaMedia;
    }
}
