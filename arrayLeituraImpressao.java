import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] numeros = new int[3];
        int indice;

        for (indice = 0; indice < numeros.length; indice++) {
            System.out.print("Digite o número " + (indice + 1) + ": ");
            numeros[indice] = entrada.nextInt();
        }

        System.out.println("Números armazenados:");

        for (indice = 0; indice < numeros.length; indice++) {
            System.out.println(numeros[indice]);
        }

        entrada.close();
    }
}