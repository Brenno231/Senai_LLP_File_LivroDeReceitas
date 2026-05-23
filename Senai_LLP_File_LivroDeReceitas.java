import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Senai_LLP_File_LivroDeReceitas {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String ingredientes[] = new String[100];
        String descricoes[] = new String[100];
        String quantidades[] = new String[100];
        String instrucoes[] = new String[100];
        int i = 0;
        int j = 0;
        System.out.println("Digite o nome da receita!!!");
        String nomeReceita = ler.nextLine();
        System.out.println("Digite o ingrediente:");
        ingredientes[i] = ler.nextLine();
        System.out.println("Digite a descrição do ingrediente ou NADA para parar:");
        descricoes[i] = ler.nextLine();
        while (i < ingredientes.length && descricoes[i].length() > 0) {
            System.out.println("Digite a quantidade desse ingrediente:");
            quantidades[i] = ler.nextLine();
            i++;
            if (i < ingredientes.length) {
                System.out.println("Digite o ingrediente:");
                ingredientes[i] = ler.nextLine();
                System.out.println("Digite a descrição do ingrediente ou NADA para parar:");
                descricoes[i] = ler.nextLine();
            }
        }
        System.out.println("Digite o passo 1 da receita ou NADA para parar:");
        instrucoes[j] = ler.nextLine();
        while (j < instrucoes.length && instrucoes[j].length() > 0) {
            j++;
            if (j < instrucoes.length) {
                System.out.printf("Digite o passo %d da receita ou NADA para parar:", (j + 1));
                instrucoes[j] = ler.nextLine();
            }
        }
        String nomeArquivo = nomeReceita.replace(" ", "_") + ".txt";
        try {
            FileWriter arquivo = new FileWriter(nomeArquivo);
            PrintWriter gravar = new PrintWriter(arquivo);
            gravar.println(nomeReceita);
            gravar.println();
            gravar.println("Ingredientes:");
            for (int cont = 0; cont < i; cont++) {
                gravar.printf(
                    "%d. Ingrediente: %s - Descricao: %s - Quantidade: %s%n",
                    cont + 1,
                    ingredientes[cont],
                    descricoes[cont],
                    quantidades[cont]
                );
            }
            gravar.println();
            gravar.println("Instrucoes:");
            for (int cont = 0; cont < j; cont++) {
                gravar.printf("Passo %d: %s\n", cont + 1, instrucoes[cont]);
            }
            gravar.close();
            arquivo.close();
            System.out.println("Receita salva com sucesso no arquivo: " + nomeArquivo);
        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo.");
            System.out.println(e.getMessage());
        }
    }
}