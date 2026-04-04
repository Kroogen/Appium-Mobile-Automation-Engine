package com.mario.automation.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Logs {
    public static void trace(Class<?> clazz, String format, Object... args) {
        Logger log = LogManager.getLogger(clazz);
        log.trace(format(format, args));
    }

    public static void debug(Class<?> clazz, String format, Object... args) {
        Logger log = LogManager.getLogger(clazz);
        log.debug(format(format, args));
    }

    public static void info(Class<?> clazz, String format, Object... args) {
        Logger log = LogManager.getLogger(clazz);
        log.info(format(format, args));
    }

    public static void warn(Class<?> clazz, String format, Object... args) {
        Logger log = LogManager.getLogger(clazz);
        log.warn(format(format, args));
    }

    public static void error(Class<?> clazz, String format, Object... args) {
        Logger log = LogManager.getLogger(clazz);
        log.error(format(format, args));
    }

    private static String format(String format, Object... args) {
        if (args.length > 0) {
            return String.format(format, args);
        }
        return format;
    }
}
