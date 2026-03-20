import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Stack;

public class Card implements ActionListener
{
    private String suit;
    private String color;
    private String rank;
    private boolean faceup;
    private ImageIcon front;
    private ImageIcon back;
    private JButton button;
    private String pileLocation;
    private int tabLocation;
    private int location1;
    private int location2;
    public Card(String s, String r, ImageIcon f, ImageIcon b)
    {
        suit = s;
        rank = r;
        if(s.equals("spades") || s.equals("clubs"))
            color = "black";
        else
            color = "red";
        //code for card identity
        faceup = false;
        front = f;
        back = b;
        //code for which side is up, and the ImageIcon for each side
        button = new JButton();
        button.setSize(100, 100);
        setImage(faceup);
        button.setEnabled(true);
        button.setVisible(true);
        button.addActionListener(this);
        //code for button setup
    }

    public void setFaceup(boolean f)
    {
        faceup = f;
        setImage(f);
    }
    public void setImage(boolean f)
    {
        if(f)
        {
            button.setIcon(front);
        }
        else
        {
            button.setIcon(back);
        }
    }
    public void setLocation(int l1, int l2)
    {
        location1 = l1;
        location2 = l2;
        button.setLocation(location1, location2);
    }
    public void setPileLocation(String n)
    {
        pileLocation = n;
    }
    public void setTabLocation(int n)
    {
        tabLocation = n;
    }

    public JButton getButton()
    {
        return button;
    }
    public String getRank()
    {
        return rank;
    }
    public String getSuit()
    {
        return suit;
    }
    public String getColor()
    {
        return color;
    }
    public boolean getFaceUp()
    {
        return faceup;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (pileLocation) {
            case "Draw" -> CardSupply.draw();
            case "Discard" -> {
                if (rank.equals("ace")) {
                    Foundation.addCard(CardSupply.removeCard(), suit);
                    System.out.println("Ace of " + suit + " moved to foundation");
                    break;
                } else {
                    String foundLoc = Foundation.searchFoundation(rank, suit);
                    if (foundLoc != null) {
                        Card c = CardSupply.removeCard();
                        Foundation.addCard(c, foundLoc);
                        System.out.println(rank + " of " + suit + " moved to foundation");
                        if (rank.equals("king") && Foundation.win()) {
                            TextFields.enableWin();
                        }
                        break;
                    }
                }
                int i = Tableu.searchTableu(color, rank);
                if (i != -1) {
                    Card c = CardSupply.removeCard();
                    Tableu.addCard(i, c);
                    System.out.println(rank + " of " + suit + " moved to tableu");
                }
            }
            case "Tableu" -> {
                if (!faceup && Tableu.getTopCard(tabLocation).getRank().equals(rank) && Tableu.getTopCard(tabLocation).getSuit().equals(suit)) {
                    setFaceup(true);
                    System.out.println("Flipped over " + rank + " of " + suit);
                    break;
                } else if (!faceup) {
                    break;
                }
                if (rank.equals("ace")) {
                    Foundation.addCard(Tableu.removeCard(tabLocation), suit);
                    System.out.println("Ace of " + suit + " moved to foundation");
                    break;
                } else if(Tableu.getTopCard(tabLocation).getRank().equals(rank) && Tableu.getTopCard(tabLocation).getSuit().equals(suit))
                {
                    String foundLoc = Foundation.searchFoundation(rank, suit);
                    if (foundLoc != null) {
                        Card c = Tableu.removeCard(tabLocation);
                        Foundation.addCard(c, foundLoc);
                        System.out.println(rank + " of " + suit + " moved to foundation");
                        if (rank.equals("king") && Foundation.win()) {
                            TextFields.enableWin();
                        }
                        break;
                    }
                }
                int i = Tableu.searchTableu(color, tabLocation, rank);
                if (i != -1) {
                    Card top = Tableu.getTopCard(tabLocation);
                    if (top.getRank().equals(rank) && top.getSuit().equals(suit)) {
                        Card c = Tableu.removeCard(tabLocation);
                        Tableu.addCard(i, c);
                        System.out.println(rank + " of " + suit + " moved to tableu");
                    } else {
                        Stack<Card> temp = new Stack<>();
                        while (!top.getRank().equals(rank) || !top.getSuit().equals(suit)) {
                            temp.push(Tableu.removeCard(tabLocation));
                            top = Tableu.getTopCard(tabLocation);
                        }
                        Tableu.addCard(i, Tableu.removeCard(tabLocation));
                        while (!temp.isEmpty()) {
                            Tableu.addCard(i, temp.pop());
                        }
                        System.out.println("Cards moved to tableu from " + rank + " of " + suit);
                    }
                }
            }
            case "Foundation" -> {
                if (!rank.equals("ace")) {
                    int i = Tableu.searchTableu(color, rank);
                    if (i != -1) {
                        Card c = Foundation.draw(suit);
                        Tableu.addCard(i, c);
                        System.out.println(rank + " of " + suit + " moved to tableu");
                    }
                }
            }
        }
    }
}
