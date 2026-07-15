package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.abstractFactory;

public class ToyotaFactory implements CarsFactory
{

    @Override
    public Sedan createSedan() {
        return new ToyotaSedan();
    }

    @Override
    public Coupe createCoupe() {
        return new ToyotaCoupe();
    }
}
