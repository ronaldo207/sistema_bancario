import java.util.Scanner;

public class cadastro_login {
    private static String emailCadastrado = null;
    private static String senhaCadastrada = null;

    public static String executar(Scanner scanner) {  // <- String aqui, não void!
        int opcao = 0;

        while (true) {
            System.out.println("\n1- Login");
            System.out.println("2- Cadastro");
            System.out.println("3- Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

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
                        return email;  // <- retorna o email pro Main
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
                    } else if (!csenha.equals(cfsenha)) {
                        System.out.println("As senhas não são iguais.");
                    } else {
                        emailCadastrado = cemail;
                        senhaCadastrada = csenha;
                        System.out.println("Cadastro realizado! Agora faça login.");
                    }
                    break;

                case 3:
                    System.out.println("Saindo...");
                    return null;  // <- retorna null se sair sem logar

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}