package application;

import entities.Circle;
import entities.Triangle;
import org.w3c.dom.ls.LSOutput;
import services.Shape;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    static void main() {
        Scanner sc = new Scanner(System.in);
        List<Shape> shapes = new ArrayList<>();

        System.out.println("Shape quantity: ");
        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.println("Shape? (c/t) ");
            char shape = sc.next().charAt(0);

            if(shape == 'c'){
                System.out.println("Type the radius: ");
                double radius = sc.nextDouble();
                Shape shapeC = new Circle(radius);
                double area = shapeC.calculateArea();
                shapes.add(shapeC);
            }
            else{
                System.out.println("Type the Height: ");
                double height = sc.nextDouble();
                System.out.println("type the lenght: ");
                double lenght = sc.nextDouble();
                Shape shapeT = new Triangle(height, lenght);
                double area = shapeT.calculateArea();
                shapes.add(shapeT);
            }

        }
        System.out.println(shapes);

    }

}
