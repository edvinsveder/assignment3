import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.
public class DrawPanel extends JPanel implements ModelObserver {
    private CarModel model;
    private Map<String, BufferedImage> images = new HashMap<>(); // Model name -> picture

    public DrawPanel(int width, int height, CarModel model) {
        this.model = model;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.green);
        loadImage("Volvo240");
        loadImage("Saab95");
    }

    private void loadImage(String modelName) {
        try {
            images.put(modelName, ImageIO.read(
                    DrawPanel.class.getResourceAsStream("pics/" + modelName + ".jpg")));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void modelChanged() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car : model.getCars()) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            g.drawImage(images.get(car.getModelName()), x, y, null);
        }
    }
}
