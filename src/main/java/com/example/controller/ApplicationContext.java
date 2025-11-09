package com.example.controller;

import java.util.concurrent.atomic.AtomicLong;

public class ApplicationContext {
    private static final AtomicLong installmentIdGenerator = new AtomicLong(1);

    public static long getNextInstallmentId() {
        return installmentIdGenerator.getAndIncrement();
    }

    public static void setCurrentInstallmentId(long currentId) {
        installmentIdGenerator.set(currentId);
    }
}