package com.wgz.flag.enums;

public enum MessageType {
    PRIVATE(1),
    GROUP(2);

    private final int value;

    MessageType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}