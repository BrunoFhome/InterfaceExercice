package entities;

import services.Shape;

public class Triangle implements Shape {

    private double height;
    private double lenght;

    public Triangle(double height, double lenght) {
        this.height = height;
        this.lenght = lenght;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getLenght() {
        return lenght;
    }

    public void setLenght(double lenght) {
        this.lenght = lenght;
    }

    @Override
    public double calculateArea() {
        return (height * lenght) / 2;
    }

//    @Override
//    public double calculatePerimeter() {
//        return 0;
//    }

    @Override
    public String toString() {
        return "Triangle{" +
                "Area: " + calculateArea() +
                '}';
    }
}


