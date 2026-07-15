package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.prototype;

public class VersionControlRunner {
    public static void main(String[] args) {
        Project project = new Project(1, "Project 1", "Source code 1");
        ProjectFactory projectFactory = new ProjectFactory(project);
        Project projectCopy = projectFactory.createProject();
        System.out.println(projectCopy.getSourceCode());
    }
}
