package validar;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.JOptionPane;

public class Validar {

    public static final DateTimeFormatter FORMATO_DATA_BR =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static boolean lerSimNao(String mensagem) {
        while (true) {
            String resposta = JOptionPane.showInputDialog(mensagem);

            if (resposta == null) {
                return false;
            }

            resposta = resposta.trim().toUpperCase();

            if (resposta.equals("S")) {
                return true;
            } else if (resposta.equals("N")) {
                return false;
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Entrada inválida! Digite apenas S para Sim ou N para Não."
                );
            }
        }
    }

    public static boolean validarTexto(String entrada) {
        return entrada != null && !entrada.trim().isEmpty();
    }

    public static boolean validarValor(String entrada) {
        if (entrada == null || entrada.trim().isEmpty()) {
            return false;
        }
        try {
            double valor = parseValor(entrada);
            return valor > 0 && Double.isFinite(valor);
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static double parseValor(String entrada) {
        String normalizado = entrada.trim().replace(",", ".");
        return Double.parseDouble(normalizado);
    }

    public static boolean validarData(String entrada) {
        if (entrada == null || entrada.trim().isEmpty()) {
            return false;
        }
        String texto = entrada.trim();
        try {
            if (texto.contains("/")) {
                LocalDate.parse(texto, FORMATO_DATA_BR);
                return true;
            } else {
                LocalDate.parse(texto);
                return true;
            }
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static LocalDate parseData(String entrada) {
        String texto = entrada.trim();
        if (texto.contains("/")) {
            return LocalDate.parse(texto, FORMATO_DATA_BR);
        }
        return LocalDate.parse(texto);
    }
}
