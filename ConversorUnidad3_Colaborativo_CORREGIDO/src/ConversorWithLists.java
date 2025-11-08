
public class ConversorWithLists {
    public static String convertir(int numero, int base) {
        if (numero == 0) return "0";

        StackManual<Integer> pila = new StackManual<>();
        while (numero > 0) {
            pila.push(numero % base);
            numero /= base;
        }

        StringBuilder resultado = new StringBuilder();
        while (!pila.isEmpty()) {
            int digito = pila.pop();
            if (digito < 10) resultado.append(digito);
            else resultado.append((char) ('A' + (digito - 10)));
        }

        return resultado.toString();
    }
}
