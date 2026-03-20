import java.util.ArrayList;
import java.util.Stack;

public class CardSupply {
    private static Stack<Card> draw;
    private static Stack<Card> discard;
    public static void setCards(ArrayList<Card> deck)
    {
        draw = new Stack<>();
        for(int i = 0; i < deck.size(); i++)
        {
            Card c = deck.get(i);
            c.setPileLocation("Draw");
            c.setLocation(100, 600);
            //deck.get(i).getButton().setEnabled(false);
            Window.addButtonToLayers(c.getButton(), i);
            draw.add(c);
        }
        //draw.peek().getButton().setEnabled(true);
        discard = new Stack<>();
    }
    public static void draw()
    {
        if(!draw.isEmpty())
        {
            draw.peek().setPileLocation("Discard");
            draw.peek().setLocation(250, 600);
            Window.putButtonToLayers(draw.peek().getButton(), discard.size());
            discard.push(draw.pop());
            discard.peek().setFaceup(true);
            //draw.peek().getButton().setEnabled(true);
        }
    }
    public static void empty()
    {
        while(!discard.isEmpty())
        {
            discard.peek().setPileLocation("Draw");
            discard.peek().setLocation(100, 600);
            Window.putButtonToLayers(discard.peek().getButton(), draw.size());
            draw.push(discard.pop());
            draw.peek().setFaceup(false);
        }
    }
    public static Stack<Card> getDraw()
    {
        return draw;
    }
    public static Card removeCard()
    {
        return discard.pop();
    }
}
