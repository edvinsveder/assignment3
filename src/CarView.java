import javax.swing.*;
import java.awt.*;

// The view in the MVC pattern. Shows the cars and the buttons, but doesn't know what the buttons do.
public class CarView extends JFrame {
    private static final int X = 800;
    private static final int Y = 800;

    private DrawPanel drawPanel;
    private JPanel controlPanel = new JPanel();
    private JPanel gasPanel = new JPanel();
    private JLabel gasLabel = new JLabel("Amount of gas");
    // Initial value 50, min 0, max 100, step 1
    private JSpinner gasSpinner = new JSpinner(new SpinnerNumberModel(50, 0, 100, 1));

    public CarView(String title, CarModel model) {
        drawPanel = new DrawPanel(X, Y-240, model);
        model.addObserver(drawPanel);

        this.setTitle(title);
        // Set the size of the content, so that the window border doesn't cover the cars
        this.getContentPane().setPreferredSize(new Dimension(X, Y-40));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
        this.add(drawPanel);

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);
        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(4,2));
        controlPanel.setPreferredSize(new Dimension((X/2)+4, 200));
        controlPanel.setBackground(Color.CYAN);
        this.add(controlPanel);
    }

    public void addButton(String label, Runnable action) {
        JButton button = new JButton(label);
        button.addActionListener(e -> action.run());
        controlPanel.add(button);
    }

    // Used for the start and stop buttons
    public void addLargeButton(String label, Color background, Color foreground, Runnable action) {
        JButton button = new JButton(label);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setPreferredSize(new Dimension(X/5-15, 200));
        button.addActionListener(e -> action.run());
        this.add(button);
    }

    public int getGasAmount() {
        return (int) gasSpinner.getValue();
    }

    // Shows the window, called when all buttons have been added
    public void display() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setLocationRelativeTo(null); // Center the window
        this.setVisible(true);
    }
}
