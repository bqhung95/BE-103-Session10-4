//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Car c = new Car();

        c.accelerate();
        c.printStatus();
        System.out.println();
        c.accelerate(20);
        c.printStatus();
        System.out.println();
        c.accelerate(20,1);
        c.printStatus();
    }
}