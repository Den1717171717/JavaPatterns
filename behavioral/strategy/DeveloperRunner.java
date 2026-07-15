package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.behavioral.strategy;

import java.util.concurrent.locks.StampedLock;

public class DeveloperRunner {
    public static void main(String[] args) {

                ActivityFactory factory = createFactory("coding");
        Developer developer = new Developer();
        developer.setActivity( factory.writeCode());
        developer.executeActivity();
        developer.setActivity(factory.writeCode());
        developer.executeActivity();
        developer.setActivity( factory.writeCode());
        developer.executeActivity();
    }
    public static ActivityFactory createFactory(String specialty) {
        if (specialty.equalsIgnoreCase("reading")) {
            return new ReadingFactory();
        }
        if (specialty.equalsIgnoreCase("coding")) {
            return new CodingFactory();
        }
        return null;
    }
}
