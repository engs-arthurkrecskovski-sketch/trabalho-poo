package atv9;
public class Arqueiro extends Unidade {
    @Override
    public void mover() { System.out.println("Arqueiro: Move 1 casa"); }
    @Override
    public void atacar() { System.out.println("Arqueiro: Ataca a distância"); }
}