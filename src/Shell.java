public class Shell extends Ordenamiento {
    @Override
    public Resultado ordenar(int[] arreglo, boolean ascendente) {
        int[] arr = arreglo.clone();
        int comparaciones = 0, cambios = 0, iteraciones = 0;

        System.out.println("Arreglo original:");
        imprimirArreglo(arr);

        for (int gap = arr.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                int temp = arr[i];
                int j = i;
                iteraciones++;

                while (j >= gap && (ascendente ? arr[j - gap] > temp : arr[j - gap] < temp)) {
                    comparaciones++;
                    arr[j] = arr[j - gap];
                    j -= gap;
                    cambios++;
                    imprimirArreglo(arr);
                }
                arr[j] = temp;
                imprimirArreglo(arr);
            }
        }

        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arr);

        return new Resultado(comparaciones, cambios, iteraciones);
    }
}
