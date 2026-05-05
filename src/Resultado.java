public class Resultado {
    public int comparaciones;
    public int cambios;
    public int iteraciones;

    public Resultado(int comparaciones, int cambios, int iteraciones) {
        this.comparaciones = comparaciones;
        this.cambios = cambios;
        this.iteraciones = iteraciones;
    }

    @Override
    public String toString() {
        return "Comparaciones: " + comparaciones +
               ", Cambios: " + cambios +
               ", Iteraciones: " + iteraciones;
    }
}

