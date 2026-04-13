import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bem-vindo ao Banco ===");

        // faz login primeiro
        String usuarioLogado = cadastro_login.executar(scanner);

        // se saiu sem logar, encerra
        if (usuarioLogado == null) {
            System.out.println("Até logo!");
            scanner.close();
            return;
        }

        // cria a conta com o nome do usuário logado
        depositar conta = new depositar(usuarioLogado, 0.0);
        int opcao = 0;

        System.out.println("\n=== Menu Bancário ===");

        while (opcao != 4) {
            System.out.println("\n1- Depositar");
            System.out.println("2- Sacar");
            System.out.println("3- Ver saldo");
            System.out.println("4- Sair");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Valor para depositar:");
                    double vDep = scanner.nextDouble();
                    conta.depositar(vDep);
                    break;

                case 2:
                    System.out.println("Valor para sacar:");
                    double vSaq = scanner.nextDouble();
                    conta.sacar(vSaq);
                    break;

                case 3:
                    conta.verSaldo();
                    break;

                case 4:
                    System.out.println("Saindo... Até logo, " + usuarioLogado + "!");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        scanner.close();
    }
}