package org.benf.cfr.tests;

public enum EnumConstantAnnotations {
    @Deprecated
    @Marker("first")
    FIRST,
    PLAIN,
    @Marker("last")
    LAST {
        @Override
        public String toString() {
            return "last";
        }
    };

    public @interface Marker {
        String value();
    }
}
