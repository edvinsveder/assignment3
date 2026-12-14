import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// MVC - Model
public class CarModel {
    private static final int MAX_CARS = 10;

    private List<Car> cars = new ArrayList<>();
    private List<ModelObserver> observers = new ArrayList<>();
    private int width;
    private int height;

    public CarModel(int width, int height) { // Constructor - set initial size of car
        this.width = width;
        this.height = height;
    }

    public void addObserver(ModelObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers() {
        for (ModelObserver observer : observers) {
            observer.modelChanged();
        }
    }

    // Moves all cars one step. Check colission with walls
    public void update() {
        for (Car car : cars) {
            car.move();
            if (car.getX() <= 0 || car.getX() >= width) {
                car.invertCar();
            }
            if (car.getY() <= 0 || car.getY() >= height) {
                car.turnRight();
                car.turnRight();
            }
        }
        notifyObservers();
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public void addCar(Car car) {
        if (cars.size() >= MAX_CARS) return;
        int i = cars.size();
        car.setStartPos(20 + (i % 5) * 130, 20 + (i / 5) * 100);
        cars.add(car);
        notifyObservers();
    }

    public void removeCar() {
        if (cars.isEmpty()) return;
        cars.remove(cars.size() - 1);
        notifyObservers();
    }

    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void startAll() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopAll() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof HasTurbo) {
                ((HasTurbo) car).setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof HasTurbo) {
                ((HasTurbo) car).setTurboOff();
            }
        }
    }
}
