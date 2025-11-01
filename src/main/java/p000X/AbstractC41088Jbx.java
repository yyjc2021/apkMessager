package p000X;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: X.Jbx */
/* loaded from: classes8.dex */
public abstract class AbstractC41088Jbx {
    public static final String A00(double d) {
        double d2 = d * 0.001d;
        return d2 >= 0.0d ? C18N.A0x(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)) : "";
    }

    public static final String A01(double d) {
        double d2 = d * 6.21371E-4d;
        return d2 >= 0.0d ? C18N.A0x(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)) : "";
    }
}
