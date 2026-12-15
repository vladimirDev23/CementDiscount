package org.vladimirkosenko;

import java.nio.file.Path;

public class OrderSourceFactory {

    public OrderSource create(Path file) {
        var name = file.getFileName().toString();

        if (name.endsWith(".txt")) {
            return new TxtOrderSourceAdapter();
        }

        if (!name.contains(".")) {
            return new HashOrderSourceAdapter();
        }

        throw new IllegalArgumentException("Unsupported file format: " + name);
    }
}