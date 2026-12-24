import javax.swing.JFrame;
import javax.swing.JPanel;

public class StackGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Stack Visualizer");
        JPanel panel = new JPanel();

        frame.add(panel);

        frame.setSize(600, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }
}