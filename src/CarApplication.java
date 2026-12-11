void main() {
    // The 800x560 panel minus one 100x60 car picture
    CarModel model = new CarModel(700, 500);
    model.addCar(CarFactory.createVolvo240());
    model.addCar(CarFactory.createSaab95());

    CarView view = new CarView("CarSim 1.0", model);
    CarController controller = new CarController(model, view);
    new CarFleetController(model, view);

    view.display();
    controller.start();
}
