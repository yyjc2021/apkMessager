package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.7Vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156477Vh {
    public static long A00(double d) {
        int exponent = Math.getExponent(d);
        Preconditions.checkArgument(exponent <= 1023, "not a normal value");
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }
}
