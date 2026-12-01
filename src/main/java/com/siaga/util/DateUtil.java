package com.siaga.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateUtil {
    private DateUtil() {}
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static String now() { return LocalDateTime.now().format(FMT); }
    public static String today() { return LocalDateTime.now().toLocalDate().toString(); }
}