package atv10;
import java.util.ArrayList;
import java.util.List;

public class Pasta {
    private List<Arquivo> arquivos = new ArrayList<>();

    public void adicionar(Arquivo a) { arquivos.add(a); }

    public void abrirTodos() {
        for (Arquivo a : arquivos) {
            a.abrir();
        }
    }
}