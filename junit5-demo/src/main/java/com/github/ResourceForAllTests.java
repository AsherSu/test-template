package com.github;

public class ResourceForAllTests {
    private String resourceName;

    public ResourceForAllTests(String resourceName) {
        this.resourceName = resourceName;
        System.out.println("Resource created: " + resourceName);
    }

    public void close() {
        System.out.println("Resource closed: " + resourceName);
    }

    public String getResourceName() {
        return resourceName;
    }
}