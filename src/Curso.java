public class Curso {
    public String nombre;
    public int creditos;

    private String codigo;
    private int cupoMaximo;

    public Curso(String nombre, int creditos, String codigo, int cupoMaximo) {
        this.nombre = nombre;
        this.creditos = creditos;
        this.codigo = codigo;
        this.cupoMaximo = cupoMaximo;
    }

    public int dobleCreditos() {
        return creditos * 2;
    }

    public void mostrarInfo() {
        System.out.println("Curso: " + nombre);
        System.out.println("Créditos: " + creditos);
        System.out.println("Código: " + codigo);
        System.out.println("Cupo máximo: " + cupoMaximo);
        System.out.println("----------------");
    }
}
