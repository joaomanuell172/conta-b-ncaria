public class ContaCorrente extends Conta {

    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }
    @Override
    public void sacar(double valor) {
        this.saldo -= valor;
        System.out.println("Conta Corrente: Saque de R$" + valor + " realizado.");
    }
    public void sacar(double valor, double taxa) {
        this.saldo -= (valor + taxa);
        System.out.println("Conta Corrente: Saque de R$" + valor + " com taxa de R$" + taxa + " realizado.");
    }
}
