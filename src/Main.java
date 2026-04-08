public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Juan Pérez", "Ingenieria", 20, 9.5);
        Curso c1 = new Curso("Análisis", 5, "TSDS314", 30);
        Profesor p1 = new Profesor("Patricio Gómez", "Análisis", 40, 1000);

        e1.mostrarInfo();
        c1.mostrarInfo();
        p1.mostrarInfo();
    }
}