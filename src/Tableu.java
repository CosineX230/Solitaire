import java.util.ArrayList;
public class Tableu {
    private static ArrayList<Card> list1;
    private static ArrayList<Card> list2;
    private static ArrayList<Card> list3;
    private static ArrayList<Card> list4;
    private static ArrayList<Card> list5;
    private static ArrayList<Card> list6;
    private static ArrayList<Card> list7;
    private static ArrayList<ArrayList<Card>> tabLists;

    public static void setCards(ArrayList<Card> deck) {
        list1 = new ArrayList<>();
        list2 = new ArrayList<>();
        list3 = new ArrayList<>();
        list4 = new ArrayList<>();
        list5 = new ArrayList<>();
        list6 = new ArrayList<>();
        list7 = new ArrayList<>();

        tabLists = new ArrayList<>();
        tabLists.add(list1);
        tabLists.add(list2);
        tabLists.add(list3);
        tabLists.add(list4);
        tabLists.add(list5);
        tabLists.add(list6);
        tabLists.add(list7);

        Card c = deck.remove(0);
        c.setPileLocation("Tableu");
        c.setLocation(100, 50);
        Window.addButtonToLayers(c.getButton(), 0);
        list1.add(c);
        c.setTabLocation(1);
        list1.get(0).setFaceup(true);


        for (int i = 0; i < 2; i++) {
            c = deck.remove(0);
            c.setPileLocation("Tableu");
            c.setLocation(250, i * 40 + 50);
            Window.addButtonToLayers(c.getButton(), i);
            list2.add(c);
            c.setTabLocation(2);
        }
        list2.get(1).setFaceup(true);
        for (int i = 0; i < 3; i++) {
            c = deck.remove(0);
            c.setPileLocation("Tableu");
            c.setLocation(400, i * 40 + 50);
            Window.addButtonToLayers(c.getButton(), i);
            list3.add(c);
            c.setTabLocation(3);
        }
        list3.get(2).setFaceup(true);
        for (int i = 0; i < 4; i++) {
            c = deck.remove(0);
            c.setPileLocation("Tableu");
            c.setLocation(550, i * 40 + 50);
            Window.addButtonToLayers(c.getButton(), i);
            list4.add(c);
            c.setTabLocation(4);
        }
        list4.get(3).setFaceup(true);
        for (int i = 0; i < 5; i++) {
            c = deck.remove(0);
            c.setPileLocation("Tableu");
            c.setLocation(700, i * 40 + 50);
            Window.addButtonToLayers(c.getButton(), i);
            list5.add(c);
            c.setTabLocation(5);
        }
        list5.get(4).setFaceup(true);
        for (int i = 0; i < 6; i++) {
            c = deck.remove(0);
            c.setPileLocation("Tableu");
            c.setLocation(850, i * 40 + 50);
            Window.addButtonToLayers(c.getButton(), i);
            list6.add(c);
            c.setTabLocation(6);
        }
        list6.get(5).setFaceup(true);
        for (int i = 0; i < 7; i++) {
            c = deck.remove(0);
            c.setPileLocation("Tableu");
            c.setLocation(1000, i * 40 + 50);
            Window.addButtonToLayers(c.getButton(), i);
            list7.add(c);
            c.setTabLocation(7);
        }
        list7.get(6).setFaceup(true);

    }

    public static Card removeCard(int i)
    {
        return tabLists.get(i - 1).remove(tabLists.get(i - 1).size() - 1);
    }

    public static Card getTopCard(int i)
    {
        return tabLists.get(i - 1).get(tabLists.get(i - 1).size() - 1);
    }

    public static int searchTableu(String c, int tL, String r)
    {
        for (int i = 0; i < tabLists.size(); i++)
        {
            ArrayList<Card> list = tabLists.get(i);
            if (!list.isEmpty() && !(i + 1 == tL) && list.get(list.size() - 1).getFaceUp())
            {
                if (!c.equals(list.get(list.size() - 1).getColor()) && Deck.findRankValue(list.get(list.size() - 1).getRank()) - 1 == Deck.findRankValue(r))
                {
                    return i + 1;
                }
            }
            else if (!(i + 1 == tL) && list.isEmpty())
            {
                if (Deck.findRankValue(r) + 1 == 13)
                {
                    return i + 1;
                }
            }
        }
        return -1;
    }
    public static int searchTableu(String c, String r)
    {
        for (int i = 0; i < tabLists.size(); i++)
        {
            ArrayList<Card> list = tabLists.get(i);
            if (!list.isEmpty() && list.get(list.size() - 1).getFaceUp())
            {
                if (!c.equals(list.get(list.size() - 1).getColor()) && Deck.findRankValue(list.get(list.size() - 1).getRank()) - 1 == Deck.findRankValue(r))
                {
                    return i + 1;
                }
            }
            else
            {
                if (Deck.findRankValue(r) + 1 == 13 && list.isEmpty())
                {
                    return i + 1;
                }
            }
        }
        return -1;
    }
    public static void addCard(int i, Card c)
    {
        tabLists.get(i - 1).add(c);
        c.setPileLocation("Tableu");
        c.setLocation(100 + 150 * (i - 1), 50 + (tabLists.get(i - 1).size() - 1) * 40);
        c.setTabLocation(i);
        Window.putButtonToLayers(c.getButton(), tabLists.get(i - 1).size());
    }
    public static void disable()
    {
        for(ArrayList<Card> list : tabLists)
        {
            for(Card c : list)
            {
                c.getButton().setEnabled(false);
            }
        }
    }
}