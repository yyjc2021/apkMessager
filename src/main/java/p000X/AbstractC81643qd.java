package p000X;

/* renamed from: X.3qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC81643qd {
    public static final float A00(C41681s6 c41681s6, Integer num) {
        double d;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            d = 4.0d;
        } else if (iIntValue != 1) {
            if (iIntValue != 2) {
                throw new C0zg();
            }
            d = 4.0d;
        } else {
            d = 2.0d;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        C24750yX.A0C(c41681s6.A0E);
        return C2H6.A00(r0, jDoubleToRawLongBits);
    }

    public static final float A01(C41681s6 c41681s6, Integer num) {
        double d;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            d = 9.0d;
        } else if (iIntValue != 1) {
            if (iIntValue != 2) {
                throw new C0zg();
            }
            d = 9.0d;
        } else {
            d = 3.0d;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        C24750yX.A0C(c41681s6.A0E);
        return C2H6.A00(r0, jDoubleToRawLongBits);
    }
}
