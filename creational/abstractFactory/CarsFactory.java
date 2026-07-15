package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.abstractFactory;

public interface CarsFactory {
    Sedan createSedan();
    Coupe createCoupe();
}
