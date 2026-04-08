public class Estudiante {
    public String nombre;
    public String carrera;

    private int edad;
    private double nota;

    public Estudiante(String nombre, String carrera, int edad, double nota) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.edad = edad;
        this.nota = nota;
    }

    public double calcularPromedio() {
        return nota;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + calcularPromedio());
        System.out.println("------------------- ");
    }
}
