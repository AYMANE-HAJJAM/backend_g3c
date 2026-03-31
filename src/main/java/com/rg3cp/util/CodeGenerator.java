package com.rg3cp.util;

import org.springframework.stereotype.Component;

import java.text.DecimalFormat;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class CodeGenerator {

    private final ConcurrentHashMap<EntityCodeType, AtomicLong> counters = new ConcurrentHashMap<>();
    private final DecimalFormat formatter = new DecimalFormat("000");

    public String generate(EntityCodeType type) {
        AtomicLong counter = counters.computeIfAbsent(type, t -> new AtomicLong(0));
        long value = counter.incrementAndGet();
        return type.getPrefix() + formatter.format(value);
    }
}

