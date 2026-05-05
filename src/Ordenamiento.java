public abstract class Ordenamiento {
    public abstract Resultado ordenar(int[] arreglo, boolean ascendente);

    protected void imprimirArreglo(int[] arr) {
        for (int n : arr) System.out.print(n + " ");
        System.out.println();
    }
}
