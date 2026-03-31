package atv5;
import java.util.ArrayList;
import java.util.List;

public class MainCarrinho {
    public static void main(String[] args) {
        List<Item> mercado = new ArrayList<>();
        mercado.add(new Item("Arroz", 25.50));
        mercado.add(new Item("Feijão", 8.90));
        mercado.add(new Item("Leite", 5.20));

        for (Item i : mercado) {
            System.out.println(i); // O Java chama o toString() automaticamente aqui
        }
    }
}