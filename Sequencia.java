import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class Sequencia {

    public static void main(String[] args) {

        int tamanho = Integer.parseInt(
                JOptionPane.showInputDialog("Tamanho do vetor:")
        );

        String entrada = JOptionPane.showInputDialog(
                "Digite os números separados por espaço:"
        );

        String[] vetorEntrada = entrada.split(" ");

        List<Integer> lista = converterLista(vetorEntrada);

        int metade = tamanho / 2;
        int maiorSoma = Integer.MIN_VALUE;

        for (int k = 1; k <= metade; k++) {

            for (int i = 0; i < k; i++) {

                int somaAtual = 0;

                for (int j = i; j < lista.size(); j = j + k) {
                    somaAtual += lista.get(j);
                }

                if (somaAtual > maiorSoma) {
                    maiorSoma = somaAtual;
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Maior soma: " + maiorSoma);
    }

    public static List<Integer> converterLista(String[] vetor) {

        List<Integer> lista = new ArrayList<>();

        for (int i = 0; i < vetor.length; i++) {
            lista.add(Integer.parseInt(vetor[i]));
        }

        return lista;
    }
}