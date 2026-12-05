
package Code;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class FinalMatch extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JLabel lblNewLabel;
    private JLabel lblNewLabel_1;
    private JLabel lblNewLabel_2;

    public String titr = " ";
    public String score = " ";
    public String log = " ";

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            FinalMatch frame = new FinalMatch();
            frame.setVisible(true);
        });
    }

    public void changerLogs(List<String> loggs, String scorrr) {
        SwingUtilities.invokeLater(() -> {
            lblNewLabel_2.setText(scorrr);
            lblNewLabel.setText(
                "<html>" + String.join("<br>", loggs) + "</html>"
            );
        });
    }

    public FinalMatch() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 500, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        lblNewLabel = new JLabel(log);
        contentPane.add(lblNewLabel, BorderLayout.NORTH);

        lblNewLabel_1 = new JLabel(titr);
        contentPane.add(lblNewLabel_1, BorderLayout.CENTER);

        lblNewLabel_2 = new JLabel(score);
        contentPane.add(lblNewLabel_2, BorderLayout.SOUTH);
    }
}
