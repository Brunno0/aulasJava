import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int tentativas = 0;
        boolean acessoPermitido = false;

        do {
            System.out.print("Usuário: ");
            String usuario = entrada.nextLine();

            System.out.print("Senha: ");
            String senha = entrada.nextLine();

            tentativas++;

            acessoPermitido = usuario.equals("aluno")
                    && senha.equals("java123");

            if (acessoPermitido) {
                System.out.println("Acesso permitido.");
            } else {
                System.out.println("Usuário ou senha incorretos.");
                System.out.println(
                    "Tentativas restantes: " + (3 - tentativas)
                );
            }

        } while (!acessoPermitido && tentativas < 3);

        if (!acessoPermitido) {
            System.out.println("Limite de tentativas atingido.");
        }

        entrada.close();
    }
}