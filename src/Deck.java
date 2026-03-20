import java.awt.Image;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.ImageIcon;
public class Deck {
    private static ArrayList<Card> deck;
    private static final String[] suits = {"hearts", "diamonds", "clubs", "spades"};
    private static final String[] ranks = {"ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "jack", "queen", "king"};
    public Deck()
    {
        deck = new ArrayList<>();
        //creates two arrays for each rank and suit
        ImageIcon back = new ImageIcon("Back.png");
        Image back1 = back.getImage();
        Image backScale = back1.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        back = new ImageIcon(backScale);
        //Resizes the image for the back of every card
        for (String s : suits)
        {
            for (String r : ranks)
            {
                ImageIcon front = new ImageIcon(r + "_of_" + s + ".png");
                System.out.println(r + "_of_" + s + ".png");
                Image front1 = front.getImage();
                Image frontScale = front1.getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                front = new ImageIcon(frontScale);
                //Resizes the image for the front of each card
                Card c = new Card(s, r, front, back);
                Window.addButton(c.getButton());
                deck.add(c);
            }
        }
        //Creates a deck with 52 unique cards//

        /*Images source:
        http://code.google.com/p/vector-playing-cards*/

    }
    public void shuffle()
    {
        Collections.shuffle(deck);
    }

    public ArrayList<Card> getList()
    {
        return deck;
    }
    public static int findRankValue(String r)
    {
        for(int i = 0; i < ranks.length; i++)
        {
            if(ranks[i].equals(r))
            {
                return i;
            }
        }
        return -1;
    }
    public static void disable()
    {
        for(Card c : deck)
        {
            c.getButton().setEnabled(false);
        }
    }
}
