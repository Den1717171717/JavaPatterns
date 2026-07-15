package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.abstractFactory;

public class Developer {

    public static void main(String[] args) {
        CarsFactory factory = new ToyotaFactory();
        factory.createSedan();
        factory.createCoupe();
    }
}
