public class CarFleetController {

    public CarFleetController(CarModel model, CarView view) {
        view.addButton("Add car", () -> model.addCar(CarFactory.createRandomCar()));
        view.addButton("Remove car", () -> model.removeCar());
    }
}
