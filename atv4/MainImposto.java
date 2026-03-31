package atv4;
import java.util.ArrayList;
import java.util.List;

public class MainImposto {
    public static void main(String[] args) {
        List<Contribuinte> lista = new ArrayList<>();
        lista.add(new PessoaFisica(3000));
        lista.add(new PessoaJuridica(10000));

        double totalImposto = 0;
        for (Contribuinte c : lista) {
            totalImposto += c.calcularImposto();
        }
        System.out.println("Total de imposto arrecadado: R$ " + totalImposto);
    }
}