package empresa;

public class Practicante {
    private int horasDePractica;
    private String nombre;
    private String edad;

    public Practicante(int horasDePractica, String nombre, String edad) {
        this.horasDePractica = horasDePractica;
        this.nombre = nombre;
        this.edad = edad;
    }

    public Practicante(String nombrePracticante, int edadPracticante, double salarioPracticante, int numeroPracticantes) {
    }

    public int getHorasDePractica() {
        return horasDePractica;
    }

    public void setHorasDePractica(int horasDePractica) {
        this.horasDePractica = horasDePractica;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String describir() {
        return "Soy un practicante en formacion";
    }

    public double calcularPago() {
        return horasDePractica / 15000.;
    }

    public String trabajar() {
        return getNombre() + " esta trabajando";
    }

    public String trabajar(int horasP) {
        return getNombre() + " horas practica " + horasP + " horas.";
    }
}
