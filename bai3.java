import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

interface Command {
    void execute();
    void undo();
}

class Light {
    public void turnOn() {
        System.out.println("Đèn: Bật");
    }

    public void turnOff() {
        System.out.println("Đèn: Tắt");
    }
}

class AirConditioner {
    private int temperature = 25;

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("Điều hòa: Nhiệt độ = " + this.temperature);
    }
}

class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        System.out.print("Undo: ");
        light.turnOff();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }

    @Override
    public void undo() {
        System.out.print("Undo: ");
        light.turnOn();
    }
}

class ACSetTemperatureCommand implements Command {
    private AirConditioner ac;
    private int targetTemp;
    private int previousTemp;

    public ACSetTemperatureCommand(AirConditioner ac, int targetTemp) {
        this.ac = ac;
        this.targetTemp = targetTemp;
    }

    @Override
    public void execute() {
        previousTemp = ac.getTemperature();
        ac.setTemperature(targetTemp);
    }

    @Override
    public void undo() {
        System.out.print("Undo: ");
        ac.setTemperature(previousTemp);
    }
}

class RemoteControl {
    private Map<Integer, Command> buttons;
    private Stack<Command> undoStack;

    public RemoteControl() {
        buttons = new HashMap<>();
        undoStack = new Stack<>();
    }

    public void setCommand(int slot, Command command) {
        buttons.put(slot, command);
        System.out.println("Đã gán " + command.getClass().getSimpleName() + " cho nút " + slot);
    }

    public void pressButton(int slot) {
        Command command = buttons.get(slot);
        if (command != null) {
            command.execute();
            undoStack.push(command);
        } else {
            System.out.println("Nút " + slot + " chưa được gán lệnh nào.");
        }
    }

    public void pressUndo() {
        if (!undoStack.isEmpty()) {
            Command command = undoStack.pop();
            command.undo();
        } else {
            System.out.println("Không có thao tác nào để Undo.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RemoteControl remote = new RemoteControl();
        Light livingRoomLight = new Light();
        AirConditioner bedroomAC = new AirConditioner();

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== REMOTE CONTROL ===");
            System.out.println("1. Gán nút: Bật đèn");
            System.out.println("2. Gán nút: Tắt đèn");
            System.out.println("3. Gán nút: Set nhiệt độ điều hòa");
            System.out.println("4. Nhấn nút thực thi");
            System.out.println("5. Nhấn Undo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
                System.out.println();
                switch (choice) {
                    case 1:
                        System.out.print("Chọn số thứ tự nút muốn gán (VD: 1): ");
                        int slotOn = Integer.parseInt(scanner.nextLine());
                        remote.setCommand(slotOn, new LightOnCommand(livingRoomLight));
                        break;
                    case 2:
                        System.out.print("Chọn số thứ tự nút muốn gán (VD: 2): ");
                        int slotOff = Integer.parseInt(scanner.nextLine());
                        remote.setCommand(slotOff, new LightOffCommand(livingRoomLight));
                        break;
                    case 3:
                        System.out.print("Chọn số thứ tự nút muốn gán (VD: 3): ");
                        int slotAC = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhập nhiệt độ muốn set (VD: 26): ");
                        int temp = Integer.parseInt(scanner.nextLine());
                        remote.setCommand(slotAC, new ACSetTemperatureCommand(bedroomAC, temp));
                        break;
                    case 4:
                        System.out.print("Nhập số thứ tự nút muốn nhấn: ");
                        int slotPress = Integer.parseInt(scanner.nextLine());
                        remote.pressButton(slotPress);
                        break;
                    case 5:
                        remote.pressUndo();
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