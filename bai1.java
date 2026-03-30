import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class HardwareConnection {
    private static HardwareConnection instance;
    private boolean isConnected;

    private HardwareConnection() {
        this.isConnected = false;
    }

    public static HardwareConnection getInstance() {
        if (instance == null) {
            instance = new HardwareConnection();
        }
        return instance;
    }

    public void connect() {
        if (!isConnected) {
            System.out.println("HardwareConnection: Đã kết nối phần cứng.");
            isConnected = true;
        }
    }

    public void disconnect() {
        if (isConnected) {
            System.out.println("HardwareConnection: Đã ngắt kết nối phần cứng.");
            isConnected = false;
        }
    }
}

interface Device {
    void turnOn();
    void turnOff();
}

class Light implements Device {
    @Override
    public void turnOn() {
        System.out.println("Đèn: Bật sáng.");
    }

    @Override
    public void turnOff() {
        System.out.println("Đèn: Tắt.");
    }
}

class Fan implements Device {
    @Override
    public void turnOn() {
        System.out.println("Quạt: Bật quay.");
    }

    @Override
    public void turnOff() {
        System.out.println("Quạt: Tắt.");
    }
}

class AirConditioner implements Device {
    @Override
    public void turnOn() {
        System.out.println("Điều hòa: Bật làm mát.");
    }

    @Override
    public void turnOff() {
        System.out.println("Điều hòa: Tắt.");
    }
}

abstract class DeviceFactory {
    public abstract Device createDevice();
}

class LightFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("LightFactory: Đã tạo đèn mới.");
        return new Light();
    }
}

class FanFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("FanFactory: Đã tạo quạt mới.");
        return new Fan();
    }
}

class AirConditionerFactory extends DeviceFactory {
    @Override
    public Device createDevice() {
        System.out.println("AirConditionerFactory: Đã tạo điều hòa mới.");
        return new AirConditioner();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Device> devices = new ArrayList<>();
        HardwareConnection connection = null;
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n=== HỆ THỐNG SMART HOME ===");
            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị mới");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        connection = HardwareConnection.getInstance();
                        connection.connect();
                        break;
                    case 2:
                        System.out.println("Chọn loại: 1. Đèn | 2. Quạt | 3. Điều hòa");
                        System.out.print("Chọn: ");
                        int type = Integer.parseInt(scanner.nextLine());
                        DeviceFactory factory = null;

                        if (type == 1) factory = new LightFactory();
                        else if (type == 2) factory = new FanFactory();
                        else if (type == 3) factory = new AirConditionerFactory();
                        else {
                            System.out.println("Loại thiết bị không hợp lệ.");
                            break;
                        }

                        devices.add(factory.createDevice());
                        break;
                    case 3:
                    case 4:
                        if (devices.isEmpty()) {
                            System.out.println("Chưa có thiết bị nào được tạo.");
                            break;
                        }
                        System.out.println("Danh sách thiết bị:");
                        for (int i = 0; i < devices.size(); i++) {
                            System.out.println((i + 1) + ". Thiết bị " + (i + 1) + " (" + devices.get(i).getClass().getSimpleName() + ")");
                        }
                        System.out.print("Chọn thiết bị: ");
                        int index = Integer.parseInt(scanner.nextLine()) - 1;

                        if (index >= 0 && index < devices.size()) {
                            if (choice == 3) devices.get(index).turnOn();
                            else devices.get(index).turnOff();
                        } else {
                            System.out.println("Lựa chọn không hợp lệ.");
                        }
                        break;
                    case 0:
                        if (connection != null) {
                            connection.disconnect();
                        }
                        System.out.println("Thoát chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ.");
            }
        }
        scanner.close();
    }
}