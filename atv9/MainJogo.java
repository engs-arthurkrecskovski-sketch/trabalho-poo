package atv9;
import java.util.ArrayList;
import java.util.List;

public class MainJogo {
    public static void main(String[] args) {
        List<Unidade> exercito = new ArrayList<>();
        exercito.add(new Arqueiro());
        exercito.add(new Torre());

        for (Unidade u : exercito) {
            u.mover();
            u.atacar();
        }
    }
}