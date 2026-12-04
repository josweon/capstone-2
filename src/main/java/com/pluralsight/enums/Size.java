package com.pluralsight.enums;

public enum Size {
    SMALL("Small", "8\""),
    MEDIUM("Medium", "12\""),
    LARGE("Large", "16\"");

    private final String label;
    private final String pieSize;

    Size(String label, String pieSize) {
        this.label = label;
        this.pieSize = pieSize;
    }

    public String getPieSize() {
        return this.pieSize;
    }

    @Override
    public String toString() {
        return this.label;
    }
}
