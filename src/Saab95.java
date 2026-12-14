import java.awt.*;

// Use HasTurbo as interface instead of hardcode it to SAAB only
public class Saab95 extends Car implements HasTurbo {

    private boolean turboOn;

    public Saab95() {
        super(2, 125, Color.red, "Saab95");
        turboOn = false;
    }

    public void setTurboOn() {
        turboOn = true;
    }

    public void setTurboOff() {
        turboOn = false;
    }
    
    
    // Saab95 implements own speed factor 
    protected double speedFactor() {
        double turbo = 1;
        if(turboOn) turbo = 1.3;
        return getEnginePower() * 0.01 * turbo;
    }
}
