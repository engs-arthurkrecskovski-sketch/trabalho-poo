package atv9;
public class Torre extends Unidade {
    @Override
    public void mover() { System.out.println("Torre: Não pode mover"); }
    @Override
    public void atacar() { System.out.println("Torre: Ataca com canhão"); }
}