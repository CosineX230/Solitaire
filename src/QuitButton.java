import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class QuitButton implements ActionListener{
    private JButton quit;
    public QuitButton()
    {
        quit = new JButton();
        quit.setSize(100, 100);
        quit.setLocation(1200, 600);
        quit.setText("Give Up");
        quit.setEnabled(true);
        quit.setVisible(true);
        quit.addActionListener(this);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Deck.disable();
        Tableu.disable();
        Foundation.disable();
        TextFields.enableLose();
    }
    public JButton getQuit()
    {
        return quit;
    }
}
