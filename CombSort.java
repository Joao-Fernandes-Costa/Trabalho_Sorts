import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class CombSort {
    public static void main(String[] args) {
        String[] arquivos = {"1_D.txt", "2_D.txt", "3_D.txt", "4_D.txt", "5_D.txt", "6_D.txt", "7_D.txt"};

        for (String arquivo : arquivos) {
            System.out.println("Processando Comb Sort em: " + arquivo);
            int[] array = lerArquivo(arquivo);
            
            if (array != null) {
                long inicio = System.currentTimeMillis();
                combSort(array);
                long fim = System.currentTimeMillis();
                long tempoExecucao = fim - inicio;
                
                String nomeNovoArquivo = "comb_" + arquivo;
                salvarArquivo(nomeNovoArquivo, array, arquivo, tempoExecucao);
                System.out.println("-> Resultados e tempo salvos em: " + nomeNovoArquivo + "\n");
            }
        }
    }

    public static void combSort(int[] array) {
        int n = array.length;
        int gap = n;
        boolean trocado = true;

        while (gap != 1 || trocado) {
            gap = (gap * 10) / 13;
            if (gap < 1) {
                gap = 1;
            }

            trocado = false;
            for (int i = 0; i < n - gap; i++) {
                if (array[i] > array[i + gap]) {
                    int temp = array[i];
                    array[i] = array[i + gap];
                    array[i + gap] = temp;
                    trocado = true;
                }
            }
        }
    }

    public static int[] lerArquivo(String nomeArquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            StringBuilder conteudo = new StringBuilder();
            String linha;
            while ((linha = br.readLine()) != null) {
                conteudo.append(linha);
            }
            String texto = conteudo.toString().replace("[", "").replace("]", "").trim();
            if (texto.isEmpty()) return new int[0];
            
            String[] partes = texto.split(",");
            int[] array = new int[partes.length];
            for (int i = 0; i < partes.length; i++) {
                array[i] = Integer.parseInt(partes[i].trim());
            }
            return array;
        } catch (Exception e) {
            System.out.println("Erro ao ler: " + e.getMessage());
            return null;
        }
    }

    public static void salvarArquivo(String nomeArquivo, int[] array, String arquivoOriginal, long tempoExecucao) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeArquivo))) {
            bw.write("[");
            for (int i = 0; i < array.length; i++) {
                bw.write(String.valueOf(array[i]));
                if (i < array.length - 1) {
                    bw.write(", ");
                }
            }
            bw.write("]\n");
            
            double tempoSegundos = tempoExecucao / 1000.0;
            bw.write("O arquivo " + arquivoOriginal + " deu " + tempoSegundos + " segundos para execução.");
        } catch (Exception e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}
