import java.util.ArrayList;
public class Main {
    public static void main(String[] args)
    {
        ResetButton reset = new ResetButton();
        QuitButton quit = new QuitButton();
        TextFields fields = new TextFields();
        Window win = new Window(reset.getReset(), quit.getQuit(), fields.getWinField(), fields.getLoseField());
        Deck d = new Deck();
        d.shuffle();
        ArrayList<Card> deck = d.getList();
        Tableu.setCards(deck);
        CardSupply.setCards(deck);
        Foundation.initialize();
    }
}
