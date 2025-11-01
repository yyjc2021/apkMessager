package p000X;

/* renamed from: X.0Ly */
/* loaded from: classes.dex */
public final class C09670Ly extends AbstractC23470v9 {
    public static final int A00(double d) {
        if (Double.isNaN(d)) {
            throw AnonymousClass001.A0L("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static final int A01(float f) {
        if (Float.isNaN(f)) {
            throw AnonymousClass001.A0L("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static final long A02(double d) {
        if (Double.isNaN(d)) {
            throw AnonymousClass001.A0L("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    public C09670Ly(int i) {
    }

    public C09670Ly() {
    }
}
