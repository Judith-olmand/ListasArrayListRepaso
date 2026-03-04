import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> nombres = new ArrayList<>();

        System.out.println("Escribe 5 nombres");
        for (int i = 0; i < 5; i++) {
            String texto = sc.nextLine();
            nombres.add(texto);
        }

        System.out.println("Escribe un nombre a buscar");
        String buscar = sc.nextLine();

        if(nombres.contains(buscar)){
            System.out.println("El nombre existe en el sistema");
            for(int i = 0; i < nombres.size(); i++){
                if(nombres.get(i).equals(buscar)){
                    System.out.println("Posición " + i + " " + nombres.get(i));
                }
            }
        } else {
            System.out.println("El nombre NO existe en el sistema");
        }
    }
}
