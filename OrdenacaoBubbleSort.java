import java.io.*;                    // Importa classes para ler e escrever arquivos
import java.util.ArrayList;         // Importa lista (Collection)
import java.util.Collections;       // Importa método para ordenar lista

public class OrdenacaoBubbleSort {

    public static void main(String[] args) {
        // Cria um array de números inteiros e lê os valores do arquivo "entrada.txt"
        int[] numerosArray = lerNumerosDoArquivo("entrada.txt");

        // Mostra os números que vieram do arquivo, antes de ordenar
        System.out.println("Valores originais (Array):");
        mostrarArray(numerosArray);

        // Ordena o array usando Bubble Sort (modo manual)
        ordenarComBubbleSort(numerosArray);

        // Mostra o array já ordenado
        System.out.println("\nArray ordenado:");
        mostrarArray(numerosArray);

        // Cria uma lista (Collection) para guardar os mesmos números do array
        ArrayList<Integer> numerosCollection = new ArrayList<>();

        // Copia os valores do array para a Collection
        for (int numero : numerosArray) {
            numerosCollection.add(numero);
        }

        // Usa a função pronta do Java para ordenar a Collection
        Collections.sort(numerosCollection);

        // Mostra a Collection ordenada
        System.out.println("\nCollection ordenada:");
        mostrarLista(numerosCollection);

        // Salva os dois resultados (array e collection) em um arquivo "saida.txt"
        exportarParaArquivo("saida.txt", numerosArray, numerosCollection);
    }

    // Lê os números de um arquivo de texto e transforma em um array de int
    public static int[] lerNumerosDoArquivo(String nomeArquivo) {
        ArrayList<Integer> listaNumeros = new ArrayList<>();  // Lista temporária para guardar os números

        try (BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha = leitor.readLine(); // Lê a linha do arquivo

            if (linha != null) {
                String[] valores = linha.trim().split("\\s+"); // Divide a linha por espaços

                for (String valor : valores) {
                    listaNumeros.add(Integer.parseInt(valor)); // Converte texto para número e adiciona na lista
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }

        // Cria um array do tamanho da lista
        int[] array = new int[listaNumeros.size()];

        // Copia os valores da lista para o array
        for (int i = 0; i < listaNumeros.size(); i++) {
            array[i] = listaNumeros.get(i);
        }

        return array; // Retorna o array com os números
    }

    // Ordena o array manualmente com Bubble Sort e mostra cada troca
    public static void ordenarComBubbleSort(int[] numeros) {
        int tamanho = numeros.length; // Pega o tamanho do array
        boolean trocou; // Variável para saber se houve troca

        System.out.println("\nPassos da ordenação Bubble Sort:");

        // Repetição para passar várias vezes no array
        for (int i = 0; i < tamanho - 1; i++) {
            trocou = false; // No começo de cada volta, não teve troca ainda

            // Compara cada número com o próximo
            for (int j = 0; j < tamanho - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    // Se o número atual for maior que o próximo, troca eles de lugar

                    int temp = numeros[j];          // Salva o valor atual
                    numeros[j] = numeros[j + 1];    // Coloca o próximo no lugar do atual
                    numeros[j + 1] = temp;          // Coloca o valor salvo na posição seguinte
                    trocou = true;                  // Marca que houve troca

                    // Mostra o array depois da troca
                    System.out.print("Troca na posição " + j + ": ");
                    mostrarArray(numeros);
                }
            }

            // Se nenhuma troca aconteceu, já está ordenado
            if (!trocou) break;
        }
    }

    // Mostra os números de um array no console
    public static void mostrarArray(int[] numeros) {
        for (int n : numeros) {
            System.out.print(n + " "); // Mostra cada número separado por espaço
        }
        System.out.println(); // Pula linha
    }

    // Mostra os números de uma lista (Collection) no console
    public static void mostrarLista(ArrayList<Integer> lista) {
        for (int n : lista) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    // Salva os resultados ordenados no arquivo "saida.txt"
    public static void exportarParaArquivo(String nomeArquivo, int[] array, ArrayList<Integer> lista) {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(nomeArquivo))) {
            escritor.write("Array ordenado:\n");
            for (int n : array) {
                escritor.write(n + " "); // Escreve os números do array
            }

            escritor.write("\n\nCollection ordenada:\n");
            for (int n : lista) {
                escritor.write(n + " "); // Escreve os números da Collection
            }

            System.out.println("\nDados exportados com sucesso para " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo: " + e.getMessage());
        }
    }
}
