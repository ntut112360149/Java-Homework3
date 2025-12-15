package CH4;

public class p26 {

    public static void main(String[] args) {
        Car[] cars = new Car[2];

        cars[0] = new Car();
        cars[1] = new RacingCar();

        for (int i = 0; i < cars.length; i++) {
            Class cl = cars[i].getClass();
            System.out.println("第" + (i + 1) + "個物件的類別是" + cl);
        }
    }
}

class Car {
    protected int num;
    protected double gas;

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

class RacingCar extends Car {
    private int course;

    public RacingCar() {
        course = 0;
        System.out.println("生產了賽車");
    }

    public RacingCar(int n, double g, int c) {
        super(n, g);
        course = c;
        System.out.println("生產了編號為" + course + "的賽車");
    }

    public void setCourse(int c) {
        course = c;
        System.out.println("設定賽車的賽道號碼為" + course);
    }

    public void show() {
        System.out.println("賽車的車號為" + num);
        System.out.println("賽車的汽油量為" + gas);
        System.out.println("賽道號碼為" + course);
    }

}