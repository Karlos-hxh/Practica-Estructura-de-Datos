public class Insercion extends Ordenamiento {
    @Override
    public Resultado ordenar(int[] arreglo, boolean ascendente) {
        int[] arr = arreglo.clone();
        int comparaciones = 0, cambios = 0, iteraciones = 0;

        System.out.println("Arreglo original:");
        imprimirArreglo(arr);

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            iteraciones++;

            while (j >= 0 && (ascendente ? arr[j] > key : arr[j] < key)) {
                comparaciones++;
                arr[j + 1] = arr[j];
                j--;
                cambios++;
                imprimirArreglo(arr);
            }
            arr[j + 1] = key;
            imprimirArreglo(arr);
        }

        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arr);

        return new Resultado(comparaciones, cambios, iteraciones);
    }
}
