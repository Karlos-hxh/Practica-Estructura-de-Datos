import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        int[] arreglo = { 12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3 };
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PROGRAMA DE ORDENAMIENTO =====");
            System.out.println("1. Ejecutar ordenamientos");
            System.out.println("2. Salir");
            System.out.print("Seleccione opción: ");
            int opcion = sc.nextInt();

            if (opcion == 2) break;

            System.out.print("¿Inserción ascendente? (true/false): ");
            boolean ascIns = sc.nextBoolean();

            System.out.print("¿Shell ascendente? (true/false): ");
            boolean ascShell = sc.nextBoolean();

            Insercion ins = new Insercion();
            Shell sh = new Shell();

            System.out.println("\n--- Inserción ---");
            Resultado r1 = ins.ordenar(arreglo, ascIns);
            System.out.println(r1);

            System.out.println("\n--- Shell ---");
            Resultado r2 = sh.ordenar(arreglo, ascShell);
            System.out.println(r2);
        }
        sc.close();
    }
}
