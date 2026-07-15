package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.behavioral.strategy;

public class CodingFactory implements ActivityFactory{
    @Override
    public Activity writeCode() {
        return new Coding();
    }
}
