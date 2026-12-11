// Creates cars, so that other classes don't need to know about Volvo240 and Saab95
public class CarFactory {

    public static Car createVolvo240() {
        return new Volvo240();
    }

    public static Car createSaab95() {
        return new Saab95();
    }

    public static Car createRandomCar() {
        if (Math.random() < 0.5) {
            return createVolvo240();
        }
        return createSaab95();
    }
}
