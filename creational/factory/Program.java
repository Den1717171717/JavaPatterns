package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.factory;

import java.util.Deque;

public class Program {
    public static void main(String[] args) {
        DeveloperFactory factory = createDeveloperBySpecialty("Java");
        factory.createDeveloper().writeCode();

    }
    static DeveloperFactory createDeveloperBySpecialty(String specialty)
    {
        if (specialty.equalsIgnoreCase("java"))
        {
            return new JavaDeveloperFactory();
        }
        return null;

    }
}
