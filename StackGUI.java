import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;

public class StackGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Stack Visualizer");
        JPanel panel = new JPanel();
        JLabel title = new JLabel("Stack Visualizer");

        panel.add(title);

        frame.add(panel);

        frame.setSize(600, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}