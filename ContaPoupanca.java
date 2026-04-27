public class ContaPoupanca extends Conta {

    public ContaPoupanca(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Conta Poupança: Saque de R$" + valor + " realizado.");
        } else {
            System.out.println("Conta Poupança: Saldo insuficiente.");
        }
    }

    public void sacar(double valor, double taxa) {
        if (this.saldo >= (valor + taxa)) {
            this.saldo -= (valor + taxa);
            System.out.println("Conta Poupança: Saque de R$" + valor + " com taxa de R$" + taxa + " realizado.");
        } else {
            System.out.println("Conta Poupança: Saldo insuficiente para sacar com taxa.");
        }
    }
}
