import javax.swing.*;
import java.awt.*;

// The controller in the MVC pattern. Connects the buttons and the timer to the model.
public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    private Timer timer;

    public CarController(CarModel model, CarView view) {
        timer = new Timer(delay, e -> model.update());

        view.addButton("Gas", () -> model.gas(view.getGasAmount() / 100.0));
        view.addButton("Saab Turbo on", () -> model.turboOn());
        view.addButton("Brake", () -> model.brake(view.getGasAmount() / 100.0));
        view.addButton("Saab Turbo off", () -> model.turboOff());
        view.addButton("← Turn left ←", () -> model.turnLeft());
        view.addButton("→ Turn right →", () -> model.turnRight());
        view.addLargeButton("Start all cars", Color.blue, Color.green, () -> model.startAll());
        view.addLargeButton("Stop all cars", Color.red, Color.black, () -> model.stopAll());
    }

    public void start() {
        timer.start();
    }
}
