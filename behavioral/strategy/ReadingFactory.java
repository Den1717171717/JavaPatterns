package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.behavioral.strategy;

public class ReadingFactory implements ActivityFactory{
    @Override
    public Activity writeCode() {
       return new Reading();
    }
}
