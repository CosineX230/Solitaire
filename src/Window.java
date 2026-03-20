import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Window implements ActionListener {
    private static JFrame frame;
    private static JLayeredPane layers;
    public Window(JButton reset, JButton quit, JPanel field1, JPanel field2)
    {
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
        frame.getContentPane().setBackground(new Color(63, 124, 31));

        layers = new JLayeredPane();
        layers.setVisible(true);
        layers.add(reset);
        layers.add(quit);
        layers.add(field1);
        layers.add(field2);

        frame.add(layers);

    }
    public static void addButton(JButton b)
    {
        frame.add(b);
    }
    public static void addButtonToLayers(JButton b, int num)
    {
        layers.add(b, Integer.valueOf(num));
    }
    public static void putButtonToLayers(JButton b, int num)
    {
        layers.setLayer(b, num);
    }
    public static void bringToFront(JComponent b)
    {
        layers.moveToFront(b);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        CardSupply.empty();
    }
}
