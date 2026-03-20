import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResetButton implements ActionListener {
    private JButton reset;
    public ResetButton()
    {
        reset = new JButton();
        reset.setSize(100, 50);
        reset.setLocation(100, 700);
        reset.setText("Reset");
        reset.setEnabled(true);
        reset.setVisible(true);
        reset.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(CardSupply.getDraw().isEmpty())
            CardSupply.empty();
    }
    public JButton getReset()
    {
        return reset;
    }
}
