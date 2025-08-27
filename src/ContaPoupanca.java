public class ContaPoupanca extends Conta {

    public ContaPoupanca(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("====== Extrato Conta Poupança =====");
        super.imprimirInfo();
    }

    public void aplicarRendimento(double taxa) {
        saldo += saldo * taxa;
        System.out.println("Rendimento aplicado!");
    }
}
