import java.util.Scanner;

public class cadastro_login {
    private static String emailCadastrado = null;
    private static String senhaCadastrada = null;
    private static TipoConta tipoConta = null;

    public static String executar(Scanner scanner) {
        int opcao = 0;

        while (true) {
            System.out.println("\n1- Login");
            System.out.println("2- Cadastro");
            System.out.println("3- Sair");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Opção inválida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Email:");
                    String email = scanner.nextLine();
                    System.out.println("Senha:");
                    String senha = scanner.nextLine();

                    if (emailCadastrado == null) {
                        System.out.println("Nenhum usuário cadastrado ainda.");
                    } else if (email.equals(emailCadastrado) && senha.equals(senhaCadastrada)) {
                        System.out.println("Login realizado! Bem-vindo, " + email);
                        return email;
                    } else {
                        System.out.println("Email ou senha incorretos.");
                    }
                    break;

                case 2:
                    System.out.println("Seu email:");
                    String cemail = scanner.nextLine();
                    System.out.println("Sua senha:");
                    String csenha = scanner.nextLine();
                    System.out.println("Confirmar senha:");
                    String cfsenha = scanner.nextLine();

                    if (csenha.length() < 6) {
                        System.out.println("Senha muito curta (mínimo 6 caracteres).");
                        break;
                    } else if (!csenha.equals(cfsenha)) {
                        System.out.println("As senhas não são iguais.");
                        break;
                    }

                    // escolha do tipo de conta
                    System.out.println("Tipo de conta:");
                    System.out.println("1- Corrente");
                    System.out.println("2- Poupança");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();
                    tipoConta = (tipo == 1) ? TipoConta.CORRENTE : TipoConta.POUPANCA;


                    (tipoConta == TipoConta.CORRENTE ? "Conta Corrente" : "Poupança") +
                    System.out.println("Cadastro realizado como " +
                            (tipoConta == TipoConta.Corrente ? "Conta Corrente" : "Poupança") +
                            "! Agora faça login.");
                    break;

                case 3:
                    System.out.println("Saindo...");
                    return null;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    public static TipoConta getTipoConta() {
        return tipoConta;
    }
}