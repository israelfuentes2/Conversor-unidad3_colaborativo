
import java.util.Scanner;
import java.util.LinkedList;

public class MainCollaborative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList<String> historialSimple = new SinglyLinkedList<>();
        DoublyLinkedList<String> historialDoble = new DoublyLinkedList<>();
        LinkedList<String> historialNativo = new LinkedList<>();

        while (true) {
            System.out.println("\nCONVERSOR - PROTOCOLO COLABORATIVO (INDIVIDUAL)");
            System.out.println("1. Convertir número (manual)");
            System.out.println("2. Mostrar historial (lista simple)");
            System.out.println("3. Navegar historial (lista doble)");
            System.out.println("4. Convertir (versión nativa)");
            System.out.println("5. Mostrar historial (nativo)");
            System.out.println("6. Limpiar historiales");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Número decimal: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    String bin = ConversorWithLists.convertir(num,2);
                    String oct = ConversorWithLists.convertir(num,8);
                    String hex = ConversorWithLists.convertir(num,16);
                    String registro = num + " -> Bin:" + bin + " Oct:" + oct + " Hex:" + hex;
                    System.out.println(registro);
                    historialSimple.addLast(registro);
                    historialDoble.addLast(registro);
                }
                case 2 -> {
                    if (historialSimple.isEmpty()) System.out.println("Historial vacío.");
                    else for (int i=0; i<historialSimple.size(); i++) System.out.println(historialSimple.get(i));
                }
                case 3 -> {
                    if (historialDoble.isEmpty()) System.out.println("Historial vacío.");
                    else {
                        var cursor = historialDoble.getHead();
                        while (true) {
                            System.out.println("Actual: " + cursor.data);
                            System.out.print("(n siguiente, p anterior, q salir): ");
                            String cmd = sc.nextLine();
                            if (cmd.equals("n") && cursor.next != null) cursor = cursor.next;
                            else if (cmd.equals("p") && cursor.prev != null) cursor = cursor.prev;
                            else if (cmd.equals("q")) break;
                        }
                    }
                }
                case 4 -> {
                    System.out.print("Número decimal: ");
                    int num = sc.nextInt();
                    sc.nextLine();
                    historialNativo.add(ConversorNativo.convertir(num,2));
                }
                case 5 -> System.out.println(historialNativo);
                case 6 -> { historialSimple.clear(); historialDoble.clear(); historialNativo.clear(); }
                case 7 -> { return; }
            }
        }
    }
}
