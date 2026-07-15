package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.singleton;

public class ProgramLogger {
    private static ProgramLogger instance = new ProgramLogger();

    private ProgramLogger() {
    }

    public static ProgramLogger getInstance() {
        return instance;
    }

    public static void main(String[] args) {
        ProgramLogger.getInstance();

        System.out.println(ProgramLogger.getInstance());
    }

}
