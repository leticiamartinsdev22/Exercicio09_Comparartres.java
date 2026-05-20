import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Exercicio09_Comparar3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== EXERCICIO 09: COMPARAR TRES NUMEROS ===");

        System.out.print("Digite o 1º numero: ");
        int n1 = sc.nextInt();

        System.out.print("Digite o 2º numero: ");
        int n2 = sc.nextInt();

        System.out.print("Digite o 3º numero: ");
        int n3 = sc.nextInt();

        int maior = Math.max(n1, Math.max(n2, n3));
        int menor = Math.min(n1, Math.min(n2, n3));

        String resultado = "Maior: " + maior + "\nMenor: " + menor;

        System.out.println(resultado);

        try (PrintWriter pw = new PrintWriter(new FileWriter("COMPARAR3.txt"))) {

            pw.println(resultado);
            System.out.println("Arquivo COMPARAR3.txt salvo com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
}