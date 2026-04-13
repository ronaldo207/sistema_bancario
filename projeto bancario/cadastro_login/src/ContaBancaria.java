import java.util.ArrayList;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private TipoConta tipo;
    private ArrayList<Transacao> historico;

    public ContaBancaria(String titular, double saldoInicial, TipoConta tipo) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.tipo = tipo;
        this.historico = new ArrayList<>();
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito.");
            return;
        }
        saldo += valor;
        historico.add(new Transacao("Depósito", valor, saldo));
        System.out.printf("Depósito de R$%.2f realizado. Saldo: R$%.2f%n", valor, saldo);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
            return;
        }
        saldo -= valor;
        historico.add(new Transacao("Saque", valor, saldo));
        System.out.printf("Saque de R$%.2f realizado. Saldo: R$%.2f%n", valor, saldo);
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para transferência.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para transferência.");
            return;
        }
        saldo -= valor;
        destino.saldo += valor;
        historico.add(new Transacao("Transf. p/ " + destino.getTitular(), valor, saldo));
        destino.historico.add(new Transacao("Transf. de " + titular, valor, destino.saldo));
        System.out.printf("Transferência de R$%.2f para %s realizada!%n", valor, destino.getTitular());
    }

    public void verSaldo() {
        System.out.printf("%nTitular: %s | Tipo: %s | Saldo: R$%.2f%n",
                titular, tipo == TipoConta.CORRENTE ? "Conta Corrente" : "Poupança", saldo);
    }

    public void verHistorico() {
        if (historico.isEmpty()) {
            System.out.println("Nenhuma transação ainda.");
            return;
        }
        System.out.println("\n--- Histórico de " + titular + " ---");
        for (Transacao t : historico) {
            t.exibir();
        }
    }
}