import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;

public class StackGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Stack Visualizer");
        JPanel panel = new JPanel();
        JLabel title = new JLabel("Stack Visualizer");
        JButton pushButton = new JButton("Push");
        JButton popButton = new JButton("Pop");
        JButton peekButton = new JButton("Peek");
        JButton displayButton = new JButton("Display");
        JButton isEmptyButton = new JButton("Is Empty");
        JButton isFullButton = new JButton("Is Full");



        panel.add(pushButton);
        panel.add(popButton);
        panel.add(peekButton);
        panel.add(displayButton);
        panel.add(isEmptyButton);
        panel.add(isFullButton);

        panel.add(title);

        frame.add(panel);

        frame.setSize(600, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}