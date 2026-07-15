package org.example.examples.trickyJavaSituations.concurrentModificationException.BasePatterns.creational.prototype;

public class ProjectFactory {
    ProjectFactory(Project project) {
        this.project = project;
    }
    Project project;
    public Project createProject() {

        return (Project) project.copy();
    }

}
