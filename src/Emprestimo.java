import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Emprestimo {
    private double valor;
    private double taxaJuros;
    private Cliente cliente;

    public double calcularTotal() {
        return valor + (valor * taxaJuros);
    }
}
