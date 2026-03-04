import java.util.*;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> lista = new ArrayList<>();

        System.out.println("Escribe 5 números");
        for (int i = 0; i < 5; i++) {
            int numero = sc.nextInt();
            lista.add(numero);
        }

        System.out.println("Lista sin ordenar");
        for (Integer numero : lista) {
            System.out.print(numero + " ");
        }
        System.out.println();

        Collections.sort(lista);

        System.out.println("Lista ordenada");
        for (Integer numero : lista) {
            System.out.print(numero + " ");
        }
        System.out.println();

        lista.sort(Collections.reverseOrder());

        System.out.println("Lista ordenada al revés");
        for (Integer numero : lista) {
            System.out.print(numero + " ");
        }
    }
}
