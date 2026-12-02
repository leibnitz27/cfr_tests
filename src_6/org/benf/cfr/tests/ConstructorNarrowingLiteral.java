package org.benf.cfr.tests;

public class ConstructorNarrowingLiteral {
    private final int selected;

    private static class Limits {
        int difference;

        Limits(byte value) {
            difference = -value;
        }
    }

    public ConstructorNarrowingLiteral(byte value) {
        selected = 1;
    }

    public ConstructorNarrowingLiteral(int value) {
        selected = 2;
    }

    public ConstructorNarrowingLiteral(short first, byte second) {
        selected = 3;
    }

    private static Limits limits() {
        return new Limits((byte)-42);
    }

    public static int check() {
        return limits().difference
             + 100 * new ConstructorNarrowingLiteral((byte)-42).selected
             + 10 * new ConstructorNarrowingLiteral(-42).selected
             + new ConstructorNarrowingLiteral((short)300, (byte)5).selected;
    }
}
