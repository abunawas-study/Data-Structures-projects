
import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.BorderFactory;

public class StackGUI {

    // Connect to the existing StackVisualizer class
    private StackVisualizer stack = new StackVisualizer();
    private JPanel stackPanel;

    // Main method
    public static void main(String[] args) {
        new StackGUI();
    }

    // Constructor
    public StackGUI() {

        // Create the main application window
        JFrame frame = new JFrame("Stack Visualizer");

        // Create the main panel
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Create the title
        JLabel title = new JLabel("STACK VISUALIZER");

        // Create operation buttons
        JButton pushButton = new JButton("Push");
        JButton popButton = new JButton("Pop");
        JButton peekButton = new JButton("Peek");
        JButton displayButton = new JButton("Display");
        JButton isEmptyButton = new JButton("Is Empty");
        JButton isFullButton = new JButton("Is Full");

        // Create the button panel
        JPanel buttonPanel = new JPanel(
            new GridLayout(3, 2, 10, 10)
        );

        // Create the stack display panel
       stackPanel = new JPanel();
       stackPanel.setLayout(
        new javax.swing.BoxLayout(stackPanel, javax.swing.BoxLayout.Y_AXIS)
    );

        stackPanel.setBorder(
            BorderFactory.createTitledBorder("STACK DISPLAY")
        );

        // Add buttons to the button panel
        buttonPanel.add(pushButton);
        buttonPanel.add(popButton);
        buttonPanel.add(peekButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(isEmptyButton);
        buttonPanel.add(isFullButton);

        // PUSH button functionality
        pushButton.addActionListener(e -> {

            String input = JOptionPane.showInputDialog(
                frame, "Enter value to push:"
            );

            if (input != null) {
                try {
                    int value = Integer.parseInt(input);

                    if (stack.push(value)) {
                        JOptionPane.showMessageDialog(
                            frame,
                            value + " inserted successfully!"
                        );
                        refreshStackDisplay();
                    } else {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Stack Overflow!"
                        );
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Please enter a valid integer."
                    );
                }
            }
        });

        // Position components
        panel.add(title, BorderLayout.NORTH);
        panel.add(stackPanel, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Configure the frame
        frame.add(panel);
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }


    private void refreshStackDisplay() {

     // Clear the previous display
     stackPanel.removeAll();

     // Get the current stack elements
     int[] elements = stack.display();

    // Display the elements
     for (int i = elements.length - 1; i >= 0; i--) {

        JLabel elementLabel = new JLabel(
             String.valueOf(elements[i])
        );

        elementLabel.setHorizontalAlignment(JLabel.CENTER);
        elementLabel.setBorder(
            BorderFactory.createLineBorder(java.awt.Color.BLACK)
        );
        elementLabel.setOpaque(true);
        elementLabel.setBackground(java.awt.Color.WHITE);
        elementLabel.setMaximumSize(new java.awt.Dimension(120, 40));
        elementLabel.setPreferredSize(new java.awt.Dimension(120, 40));

       elementLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        stackPanel.add(elementLabel);
     }

    // Refresh the panel
      stackPanel.revalidate();
      stackPanel.repaint();
    }
}
