import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bem-vindo ao Banco ===");

        String usuarioLogado = cadastro_login.executar(scanner);

        if (usuarioLogado == null) {
            System.out.println("Até logo!");
            scanner.close();
            return;
        }

        TipoConta tipo = cadastro_login.getTipoConta();
        ContaBancaria conta = new ContaBancaria(usuarioLogado, 0.0, tipo);

        // conta destino fixa pra transferência (pode expandir depois)
        ContaBancaria contaDestino = new ContaBancaria("Conta Poupança", 0.0, TipoConta.POUPANCA);

        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n1- Depositar");
            System.out.println("2- Sacar");
            System.out.println("3- Transferir");
            System.out.println("4- Ver saldo");
            System.out.println("5- Histórico");
            System.out.println("6- Sair");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                System.out.println("Opção inválida, tente novamente.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("Valor para depositar:");
                    double vDep = scanner.nextDouble();
                    scanner.nextLine();
                    conta.depositar(vDep);
                    break;

                case 2:
                    System.out.println("Valor para sacar:");
                    double vSaq = scanner.nextDouble();
                    scanner.nextLine();
                    conta.sacar(vSaq);
                    break;

                case 3:
                    System.out.println("Transferir para: " + contaDestino.getTitular());
                    System.out.println("Valor:");
                    double vTrans = scanner.nextDouble();
                    scanner.nextLine();
                    conta.transferir(contaDestino, vTrans);
                    break;

                case 4:
                    conta.verSaldo();
                    break;

                case 5:
                    conta.verHistorico();
                    break;

                case 6:
                    System.out.println("Saindo... Até logo, " + usuarioLogado + "!");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }

        scanner.close();
    }
}