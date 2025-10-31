package view;

import model.Rectangle;
import model.Shape;
import model.Square;

public class Main {

    public static void main(String[] args) {
        Shape rect = new Rectangle(5.0, 10.0);
        Shape square = new Square(4.0);

        System.out.println("Área Retângulo: " + rect.getArea());
        System.out.println("Área Quadrado: " + square.getArea());
    }
}
