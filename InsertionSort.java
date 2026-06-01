import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class InsertionSort {
    public static void main(String[] args) {
        String[] arquivos = {"1_D.txt", "2_D.txt", "3_D.txt", "4_D.txt", "5_D.txt", "6_D.txt", "7_D.txt"};

        for (String arquivo : arquivos) {
            System.out.println("Processando Insertion Sort em: " + arquivo);
            int[] array = lerArquivo(arquivo);
            
            if (array != null) {
                long inicio = System.currentTimeMillis();
                insertionSort(array);
                long fim = System.currentTimeMillis();
                long tempoExecucao = fim - inicio;
                
                String nomeNovoArquivo = "insertion_" + arquivo;
                salvarArquivo(nomeNovoArquivo, array, arquivo, tempoExecucao);
                System.out.println("-> Resultados e tempo salvos em: " + nomeNovoArquivo + "\n");
            }
        }
    }

    public static void insertionSort(int[] array) {
        for (int i = 1; i < array.length; i++) {
            int chave = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > chave) {
                array[j + 1] = array[j];
                j = j - 1;
            }
            array[j + 1] = chave;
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