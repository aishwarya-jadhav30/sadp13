// Adaptee class producing constant 120V
class Socket {
    public Volt getVolt() {
        return new Volt(120);
    }
}

// Target interface for mobile charger voltage outputs
interface SocketAdapter {
    Volt get120Volt();
    Volt get12Volt();
    Volt get3Volt();
}

// Class Adapter: extends Socket (Adaptee) and implements SocketAdapter (Target)
class SocketClassAdapterImpl extends Socket implements SocketAdapter {

    @Override
    public Volt get120Volt() {
        return getVolt();
    }

    @Override
    public Volt get12Volt() {
        Volt v = getVolt();
        return convertVolt(v, 10);
    }

    @Override
    public Volt get3Volt() {
        Volt v = getVolt();
        return convertVolt(v, 40);
    }

    private Volt convertVolt(Volt v, int divisor) {
        return new Volt(v.getVolts() / divisor);
    }
}

// Model class representing Voltage
class Volt {
    private int volts;

    public Volt(int volts) {
        this.volts = volts;
    }

    public int getVolts() {
        return volts;
    }

    public void setVolts(int volts) {
        this.volts = volts;
    }
}

// Client / Demo class testing Mobile Charger Class Adapter
public class AdapterPatternTest {
    public static void main(String[] args) {
        System.out.println("=== Mobile Charger Class Adapter Demo ===");
        SocketAdapter sockAdapter = new SocketClassAdapterImpl();

        Volt v3 = sockAdapter.get3Volt();
        Volt v12 = sockAdapter.get12Volt();
        Volt v120 = sockAdapter.get120Volt();

        System.out.println("v3 volts using Class Adapter   = " + v3.getVolts() + "V");
        System.out.println("v12 volts using Class Adapter  = " + v12.getVolts() + "V");
        System.out.println("v120 volts using Class Adapter = " + v120.getVolts() + "V");
    }
}
