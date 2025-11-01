package p000X;

import java.util.Locale;

/* renamed from: X.06D, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C06D {
    public static void A00(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void A01(int i, int i2, int i3, String str) {
        if (i < i2) {
            throw AnonymousClass001.A0L(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        if (i > i3) {
            throw AnonymousClass001.A0L(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i2), Integer.valueOf(i3)));
        }
    }

    public static void A02(Object obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
    }

    public static void A03(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R(String.valueOf(obj2));
        }
    }

    public static void A04(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void A05(boolean z, Object obj) {
        if (!z) {
            throw AnonymousClass001.A0L(String.valueOf(obj));
        }
    }

    public static void A06(boolean z, String str) {
        if (!z) {
            throw AnonymousClass001.A0P(str);
        }
    }
}
