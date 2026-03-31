package atv8;
public class Loja {
    public void finalizarCompra(MetodoPagamento metodo, double valor) {
        metodo.processar(valor);
        System.out.println("Compra finalizada com sucesso!");
    }
}