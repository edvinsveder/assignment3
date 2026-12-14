import java.awt.*;

public class Volvo240 extends Car{

    private final static double trimFactor = 1.25;
    
    public Volvo240() {
        super(4, 100, Color.black, "Volvo240");
    }

    // speedFactor implemented by the subclass (Volvo) as it's different from what's used in SAAB
    protected double speedFactor() {
        return getEnginePower() * 0.01 * trimFactor;
    }
}
