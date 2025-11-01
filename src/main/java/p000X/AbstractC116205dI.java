package p000X;

/* renamed from: X.5dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC116205dI {
    public static void A00(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void A01(Object obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
    }

    public static void A02(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void A03(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void A04(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0P(String.valueOf(obj2));
        }
    }

    public static void A05(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void A06(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void A07(boolean z, Object obj) {
        if (!z) {
            throw AnonymousClass001.A0L(String.valueOf(obj));
        }
    }

    public static void A08(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
