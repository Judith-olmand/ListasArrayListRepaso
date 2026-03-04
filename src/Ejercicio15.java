import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numeros = new ArrayList<>();

        System.out.println("¿Cuántos números quiere introducir?");
        int cantidad = sc.nextInt();
        int contador = 0;
        System.out.println("Escribe los números.");
        while (contador < cantidad) { //numeros.size()<cantidad
            int numero = sc.nextInt();
            numeros.add(numero);
            contador++;
        }

        for (Integer numero : numeros) {
            System.out.print(numero + " ");
        }

        Iterator<Integer> iterador = numeros.iterator();
        while (iterador.hasNext()) {
            Integer num = iterador.next();
            if (num < 0) {
                iterador.remove();
            }
        }

        System.out.println();
        System.out.println("Sin negativos");
        for (Integer numero : numeros) {
            System.out.print(numero + " ");
        }
    }
}
