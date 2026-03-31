package com.rg3cp.util;

public enum EntityCodeType {
    PROJECT("PROJ_"),
    ZONE("ZONE_"),
    OBSERVATION("OBS_"),
    DECISION("DEC_"),
    INTERVENTION("INT_"),
    MEDIA("MED_"),
    DOCUMENT("DOC_"),
    LAB_TEST("LAB_");

    private final String prefix;

    EntityCodeType(String prefix) {
        this.prefix = prefix;
    }

    public String getPrefix() {
        return prefix;
    }
}

