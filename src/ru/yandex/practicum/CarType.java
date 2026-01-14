package ru.yandex.practicum;

public enum CarType {
    NORMAL('N'),
    ELECTRIC('E'),
    PREMIUM('P');

    private final char code;
    CarType(char code) { this.code = code; }
    public char code() { return code; }
}


