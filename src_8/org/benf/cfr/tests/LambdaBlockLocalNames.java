package org.benf.cfr.tests;

public class LambdaBlockLocalNames {
    public static Runnable nested(final StringBuilder result) {
        Character first = 'a';
        result.append(first);
        return () -> {
            Character second = 'b';
            result.append(second);
            Runnable append = () -> {
                Character third = 'c';
                result.append(third);
            };
            append.run();
        };
    }
}
