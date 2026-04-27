public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(1000.0);
        ContaPoupanca cp = new ContaPoupanca(1000.0);

        System.out.println("--- Teste de Sobrescrita ---");
        cc.sacar(200.0);
        cp.sacar(200.0);

        System.out.println("\n--- Teste de Sobrecarga (com taxas) ---");
        cc.sacar(100.0, 5.0); // Valor + Taxa
        cp.sacar(100.0, 2.0); // Valor + Taxa

        System.out.println("\n--- Saldos Finais ---");
        System.out.println("Saldo Conta Corrente: R$ " + cc.getSaldo());
        System.out.println("Saldo Conta Poupança: R$ " + cp.getSaldo());
    }
}
