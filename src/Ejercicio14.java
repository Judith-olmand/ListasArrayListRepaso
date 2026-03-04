import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        List<String> nombres = new ArrayList<>();
        String teclado;

        System.out.println("Introduce nombres. Escribe fin para terminar.");
        do {
            teclado = leer.next();
            if (!teclado.equalsIgnoreCase("fin")) {
                nombres.add(teclado);
            }
        }while (!teclado.equalsIgnoreCase("fin"));

        for(int i = 0; i < nombres.size(); i++){
            System.out.println((i+1) + ". " + nombres.get(i));
        }
        System.out.println();
    }
}
