package ex3;

public class Car implements Comparable<Car> {

    int speed;
    int price;
    String model;
    String color;

    Car(int speed, int price, String model, String color) {
        this.speed = speed;
        this.price = price;
        this.model = model;
        this.color = color;
    }

    @Override
    public String toString() {
        return model + " " + color + " " + speed + " " + price;
    }

    @Override
    public int compareTo(Car o) {

        int result = Integer.compare(this.speed, o.speed);
        if (result != 0) return result;

        result = Integer.compare(this.price, o.price);
        if (result != 0) return result;

        result = this.model.compareTo(o.model);
        if (result != 0) return result;

        return this.color.compareTo(o.color);
    }
}