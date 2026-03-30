import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Observer {
    void update(int temperature);
}

interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers();
}

class TemperatureSensor implements Subject {
    private List<Observer> observers;
    private int temperature;

    public TemperatureSensor() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void attach(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(temperature);
        }
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("\nCảm biến: Nhiệt độ = " + this.temperature);
        notifyObservers();
    }
}

class Fan implements Observer {
    @Override
    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("Quạt: Nhiệt độ thấp, tự động TẮT");
        } else if (temperature >= 20 && temperature <= 25) {
            System.out.println("Quạt: Nhiệt độ bình thường, chạy tốc độ trung bình");
        } else {
            System.out.println("Quạt: Nhiệt độ cao, chạy tốc độ mạnh");
        }
    }
}

class Humidifier implements Observer {
    @Override
    public void update(int temperature) {
        System.out.println("Máy tạo ẩm: Điều chỉnh độ ẩm cho nhiệt độ " + temperature);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TemperatureSensor sensor = new TemperatureSensor();

        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        System.out.println("Quạt: Đã đăng ký nhận thông báo");
        sensor.attach(fan);

        System.out.println("Máy tạo ẩm: Đã đăng ký nhận thông báo");
        sensor.attach(humidifier);

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== HỆ THỐNG CẢM BIẾN TỰ ĐỘNG ===");
            System.out.println("1. Thay đổi nhiệt độ");
            System.out.println("2. Hủy đăng ký Quạt");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Nhập nhiệt độ mới: ");
                        int temp = Integer.parseInt(scanner.nextLine());
                        sensor.setTemperature(temp);
                        break;
                    case 2:
                        sensor.detach(fan);
                        System.out.println("Đã hủy đăng ký nhận thông báo của Quạt.");
                        break;
                    case 0:
                        System.out.println("Đang thoát chương trình...");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nVui lòng nhập một số nguyên hợp lệ.");
            }
        }
        scanner.close();
    }
}