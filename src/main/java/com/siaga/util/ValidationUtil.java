package com.siaga.util;

public final class ValidationUtil {
    private ValidationUtil() {}

    public static boolean isBlank(String s) { return s == null || s.isBlank(); }

    public static int parseKeparahan(String s) {
        try {
            int v = Integer.parseInt(s.trim());
            if (v < 1 || v > 5) throw new IllegalArgumentException("Keparahan harus 1-5");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Keparahan harus angka 1-5");
        }
    }

    public static int parsePositiveInt(String s, String label) {
        try {
            int v = Integer.parseInt(s.trim());
            if (v < 0) throw new IllegalArgumentException(label + " tidak boleh negatif");
            return v;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " harus angka");
        }
    }

    public static double parseDouble(String s, String label) {
        try { return Double.parseDouble(s.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(label + " harus angka"); }
    }
}