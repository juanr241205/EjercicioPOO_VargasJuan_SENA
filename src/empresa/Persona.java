package empresa;

public abstract class Persona {
    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Abstracción: comportamiento que cada tipo de persona define a su manera
    public abstract String describir();

    // Abstracción y polimorfismo: cada subclase calcula pago de forma distinta
    public abstract double calcularPago();

    public abstract String generarReporte();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " {nombre='" + nombre + "', edad=" + edad + "}";
    }
}
