public class Transacao {
    private String tipo;
    private double valor;
    private double saldoApos;

    public Transacao(String tipo, double valor, double saldoApos) {
        this.saldoApos = saldoApos;
        this.valor = valor;
        this.tipo = tipo;
    }

    public void exibir(){
        System.out.printf("%-20s R$%8.2f   Saldo após: R$%.2f%n", tipo, valor, saldoApos);
    }
}
