import java.util.Scanner;

public class depositar {
    private String titular;
    private double saldo;

    public depositar(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito.");
            return;
        }
        saldo += valor;  // <- aqui SOMA, não subtrai
        System.out.printf("Depósito de R$%.2f realizado. Saldo: R$%.2f%n", valor, saldo);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;  // <- esse return faltava no seu código!
        }
        saldo -= valor;  // <- aqui SUBTRAI
        System.out.printf("Saque de R$%.2f realizado. Saldo: R$%.2f%n", valor, saldo);
    }

    public void verSaldo() {
        System.out.printf("Saldo de %s: R$%.2f%n", titular, saldo);
    }
}