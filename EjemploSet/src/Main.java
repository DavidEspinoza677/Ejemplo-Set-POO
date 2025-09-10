import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> nombres = new HashSet<>();

        System.out.println("Escribe nombres (fin para terminar):");
        while (true) {
            String nombre = sc.nextLine();
            if (nombre.equalsIgnoreCase("fin")) {
                break;
            }
            nombres.add(nombre);
        }

        System.out.println("Nombres ingresados:");
        for (String n : nombres) {
            System.out.println(n);
        }
    }
}
