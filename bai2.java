import java.util.Scanner;

interface TemperatureSensor {
    double getTemperatureCelsius();
}

class OldThermometer {
    public int getTemperatureFahrenheit() {
        return 78;
    }
}

class ThermometerAdapter implements TemperatureSensor {
    private OldThermometer oldThermometer;

    public ThermometerAdapter(OldThermometer oldThermometer) {
        this.oldThermometer = oldThermometer;
    }

    @Override
    public double getTemperatureCelsius() {
        int fahrenheit = oldThermometer.getTemperatureFahrenheit();
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        System.out.println("Nhiệt độ hiện tại: " + celsius + "°C (chuyển đổi từ " + fahrenheit + "°F)");
        return celsius;
    }
}

class Light {
    public void turnOff() {
        System.out.println("FACADE: Tắt đèn");
    }
}

class Fan {
    public void turnOff() {
        System.out.println("FACADE: Tắt quạt");
    }

    public void setLowSpeed() {
        System.out.println("FACADE: Quạt chạy tốc độ thấp");
    }
}

class AirConditioner {
    public void turnOff() {
        System.out.println("FACADE: Tắt điều hòa");
    }

    public void setTemperature(int temp) {
        System.out.println("FACADE: Điều hòa set " + temp + "°C");
    }
}

class SmartHomeFacade {
    private Light light;
    private Fan fan;
    private AirConditioner ac;
    private TemperatureSensor temperatureSensor;

    public SmartHomeFacade(Light light, Fan fan, AirConditioner ac, TemperatureSensor temperatureSensor) {
        this.light = light;
        this.fan = fan;
        this.ac = ac;
        this.temperatureSensor = temperatureSensor;
    }

    public void leaveHome() {
        light.turnOff();
        fan.turnOff();
        ac.turnOff();
    }

    public void sleepMode() {
        light.turnOff();
        ac.setTemperature(28);
        fan.setLowSpeed();
    }

    public void getCurrentTemperature() {
        temperatureSensor.getTemperatureCelsius();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();
        OldThermometer oldThermometer = new OldThermometer();
        TemperatureSensor adapter = new ThermometerAdapter(oldThermometer);

        SmartHomeFacade facade = new SmartHomeFacade(light, fan, ac, adapter);

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== BẢNG ĐIỀU KHIỂN SMART HOME ===");
            System.out.println("1. Xem nhiệt độ");
            System.out.println("2. Chế độ rời nhà");
            System.out.println("3. Chế độ ngủ");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        facade.getCurrentTemperature();
                        break;
                    case 2:
                        facade.leaveHome();
                        break;
                    case 3:
                        facade.sleepMode();
                        break;
                    case 0:
                        System.out.println("Thoát chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nVui lòng nhập số hợp lệ.");
            }
        }
        scanner.close();
    }
}