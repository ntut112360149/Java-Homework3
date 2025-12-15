package CH4;

public class p38 {

    public static void main(String[] args) {
        iVehicle[] ivc = new iVehicle[2];
        ivc[0] = new Car(1234, 20.5);
        ivc[1] = new Plane(232);

        for (int i = 0; i < ivc.length; i++) {
            ivc[i].show();
        }
    }
}

class Car implements iVehicle {
    private int num;
    private double gas;

    public Car() {
        num = 0;
        gas = 0.0;
        System.out.println("生產了車子");
    }

    public Car(int n, double g) {
        num = n;
        gas = g;
        System.out.println("生產了編號為" + num + "汽油量為" + gas + "的車子");
    }

    public void setCar(int n, double g) {
        num = n;
        gas = g;
        System.out.println("設定車號為" + num + "汽油量為" + gas);
    }

    public String toString() {
        return "車號為" + num + "汽油量為" + gas;
    }

    public void show() {
        System.out.println("車號為" + num);
        System.out.println("汽油量為" + gas);
    }
}

abstract class Vehicle {
    protected int speed;

    public void setSpeed(int s) {
        speed = s;
        System.out.println("設定速度為" + speed);
    }

    public abstract void show();
}

class Plane implements iVehicle {
    private int flight;

    public Plane(int f) {
        flight = f;
        System.out.println("生產了" + flight + "班次的飛機");
    }

    public void show() {
        System.out.println("航班號碼為" + flight);
    }
}

interface iVehicle {
    int weight = 1000;

    void show();
}