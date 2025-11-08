
import java.util.ArrayDeque;
import java.util.Deque;

public class ConversorNativo {
    public static String convertir(int numero, int base) {
        if (numero == 0) return "0";

        Deque<Integer> stack = new ArrayDeque<>();
        while (numero > 0) {
            stack.push(numero % base);
            numero /= base;
        }

        StringBuilder resultado = new StringBuilder();
        while (!stack.isEmpty()) {
            int digito = stack.pop();
            if (digito < 10) resultado.append(digito);
            else resultado.append((char) ('A' + (digito - 10)));
        }

        return resultado.toString();
    }
}
