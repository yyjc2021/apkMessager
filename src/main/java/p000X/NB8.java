package p000X;

import java.util.Comparator;

/* loaded from: classes9.dex */
public final class NB8 {
    public static final Comparator A00;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(String.valueOf(NB8.class.getName()).concat("$UnsafeComparator")).getEnumConstants();
            enumConstants.getClass();
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = MLN.A01;
        }
        A00 = comparator;
    }
}
