import java.util.Stack;

public class Foundation {
    private static Stack<Card> foundHearts;
    private static Stack<Card> foundDiamonds;
    private static Stack<Card> foundClubs;
    private static Stack<Card> foundSpades;
    public static void initialize()
    {
        foundHearts = new Stack<>();
        foundDiamonds = new Stack<>();
        foundClubs = new Stack<>();
        foundSpades = new Stack<>();
    }
    public static Card draw(String r)
    {
        switch (r) {
            case "hearts" -> {
                return foundHearts.pop();
            }
            case "diamonds" -> {
                return foundDiamonds.pop();
            }
            case "clubs" -> {
                return foundClubs.pop();
            }
            case "spades" -> {
                return foundSpades.pop();
            }
        }
        return null;
    }
    public static void addCard(Card c, String s)
    {
        switch (s) {
            case "hearts" -> {
                foundHearts.push(c);
                c.setLocation(1200, 50);
                c.setPileLocation("Foundation");
                Window.putButtonToLayers(c.getButton(), foundHearts.size() + 1);
                Window.bringToFront(c.getButton());
            }
            case "diamonds" -> {
                foundDiamonds.push(c);
                c.setLocation(1200, 160);
                c.setPileLocation("Foundation");
                Window.putButtonToLayers(c.getButton(), foundDiamonds.size() + 1);
                Window.bringToFront(c.getButton());
            }
            case "clubs" -> {
                foundClubs.push(c);
                c.setLocation(1200, 270);
                c.setPileLocation("Foundation");
                Window.putButtonToLayers(c.getButton(), foundClubs.size() + 1);
                Window.bringToFront(c.getButton());
            }
            case "spades" -> {
                foundSpades.push(c);
                c.setLocation(1200, 380);
                c.setPileLocation("Foundation");
                Window.putButtonToLayers(c.getButton(), foundSpades.size() + 1);
                Window.bringToFront(c.getButton());
            }
        }
    }
    public static String searchFoundation(String rank, String suit)
    {
        switch(suit)
        {
            case "hearts" ->
            {
                if(!foundHearts.isEmpty())
                {
                    if(Deck.findRankValue(foundHearts.peek().getRank()) + 1 == Deck.findRankValue(rank))
                    {
                        return "hearts";
                    }
                }
            }
            case "diamonds" ->
            {
                if(!foundDiamonds.isEmpty())
                {
                    if(Deck.findRankValue(foundDiamonds.peek().getRank()) + 1 == Deck.findRankValue(rank))
                    {
                        return "diamonds";
                    }
                }
            }
            case "clubs" ->
            {
                if(!foundClubs.isEmpty())
                {
                    if(Deck.findRankValue(foundClubs.peek().getRank()) + 1 == Deck.findRankValue(rank))
                    {
                        return "clubs";
                    }
                }
            }
            case "spades" ->
            {
                if(!foundSpades.isEmpty())
                {
                    if(Deck.findRankValue(foundSpades.peek().getRank()) + 1 == Deck.findRankValue(rank))
                    {
                        return "spades";
                    }
                }
            }
        }
        return null;
    }
    public static void disable()
    {
        for(Card c : foundHearts)
        {
            c.getButton().setEnabled(false);
        }
        for(Card c : foundDiamonds)
        {
            c.getButton().setEnabled(false);
        }
        for(Card c : foundClubs)
        {
            c.getButton().setEnabled(false);
        }
        for(Card c : foundSpades)
        {
            c.getButton().setEnabled(false);
        }
    }

    public static boolean win()
    {
        return foundHearts.peek().getRank().equals("king") && foundDiamonds.peek().getRank().equals("king") && foundClubs.peek().getRank().equals("king") && foundSpades.peek().getRank().equals("king");
    }
}
