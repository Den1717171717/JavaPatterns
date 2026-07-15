package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.behavioral.strategy;

public class Sleeping implements Activity{
    @Override
    public void justDoIt() {
        System.out.println("Sleeping");
    }
}
