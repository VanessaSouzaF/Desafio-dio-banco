public class App {
    public static void main(String[] args) throws Exception {

        Cliente cliente = new Cliente("Vanessa", "vanessa@email.com", "123.456.789-00");

        Conta cc = new ContaCorrente(cliente);
        Conta poupanca = new ContaPoupanca(cliente);

        cc.depositar(100);
        cc.transferir(50, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        // Testando rendimento da poupança
        ((ContaPoupanca) poupanca).aplicarRendimento(0.05);
        poupanca.imprimirExtrato();

        // Criando um cartão
        Cartao cartao = new Cartao("1234 5678 9999 0000", "12/30", "123", cliente);
        cartao.comprar(20, cc);
        cc.imprimirExtrato();

        // Criando um empréstimo
        Emprestimo emprestimo = new Emprestimo(1000, 0.1, cliente);
        System.out.println("Empréstimo total a pagar: R$ " + emprestimo.calcularTotal());
    }
}

