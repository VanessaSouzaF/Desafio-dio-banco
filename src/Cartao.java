import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Cartao {
    private String numero;
    private String validade;
    private String cvv;
    private Cliente cliente;

    public void comprar(double valor, Conta conta) {
        if (conta.getSaldo() >= valor) {
            conta.sacar(valor);
            System.out.println("Compra de R$" + valor + " realizada no cartão " + numero);
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }
}
