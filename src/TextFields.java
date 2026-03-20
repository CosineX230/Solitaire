import java.awt.*;
import javax.swing.*;

public class TextFields {
    private static JPanel winField;
    private static JPanel loseField;
    public TextFields()
    {
        winField = new JPanel();
        JLabel label1 = new JLabel("Congrats! Thank you for playing!");
        label1.setFont(new Font("serif", Font.PLAIN, 52));
        winField.add(label1, SwingConstants.CENTER);
        winField.setSize(700, 75);
        winField.setLocation(380, 600);
        winField.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        winField.setAlignmentY(JComponent.CENTER_ALIGNMENT);
        winField.setBackground(Color.GRAY);
        winField.setVisible(false);


        loseField = new JPanel();
        JLabel label2 = new JLabel("Better luck next time?");
        label2.setFont(new Font("serif", Font.PLAIN, 52));
        loseField.add(label2, SwingConstants.CENTER);
        loseField.setSize(700, 75);
        loseField.setLocation(380, 600);
        loseField.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        loseField.setAlignmentY(JComponent.CENTER_ALIGNMENT);
        loseField.setBackground(Color.GRAY);
        loseField.setVisible(false);
    }
    public JPanel getWinField()
    {
        return winField;
    }
    public JPanel getLoseField()
    {
        return loseField;
    }
    public static void enableWin()
    {
        winField.setVisible(true);
    }
    public static void enableLose()
    {
        loseField.setVisible(true);
    }
}
