package atv2;
public class MainRedeSocial {
    public static void main(String[] args) {
        RedeSocial insta = new Instagram("@user_insta");
        RedeSocial tt = new Twitter("@user_tt");

        insta.postar("Minha viagem!");
        tt.postar("Este é um tweet curto.");
    }
}