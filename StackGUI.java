import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class StackGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Stack Visualizer");
        JPanel panel = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Stack Visualizer");
        JButton pushButton = new JButton("Push");
        JButton popButton = new JButton("Pop");
        JButton peekButton = new JButton("Peek");
        JButton displayButton = new JButton("Display");
        JButton isEmptyButton = new JButton("Is Empty");
        JButton isFullButton = new JButton("Is Full");
        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JPanel stackPanel = new JPanel();



        buttonPanel.add(pushButton);
        buttonPanel.add(popButton);
        buttonPanel.add(peekButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(isEmptyButton);
        buttonPanel.add(isFullButton);

         stackPanel.setBorder(
     javax.swing.BorderFactory.createTitledBorder("STACK DISPLAY")
    );

        panel.add(title, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(stackPanel, BorderLayout.CENTER);
       

        frame.add(panel);

        frame.setSize(600, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}