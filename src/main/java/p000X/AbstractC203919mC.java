package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203919mC {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C209599xv A00(Double d, Double d2, Integer num, boolean z) {
        int iIntValue;
        double dDoubleValue;
        C209599xv c209599xv;
        if (d != null && d2 != null) {
            double dDoubleValue2 = d.doubleValue();
            if (dDoubleValue2 > 0.0d) {
                dDoubleValue = d2.doubleValue();
                if (dDoubleValue > 0.0d) {
                    iIntValue = 0;
                    c209599xv = new C209599xv();
                    c209599xv.A02 = 4;
                    c209599xv.A00 = dDoubleValue2;
                }
            }
        } else {
            if (!z) {
                return C209599xv.A05;
            }
            if (num == null || (iIntValue = num.intValue()) == 0) {
                return C209599xv.A04;
            }
            dDoubleValue = 0.5d;
            c209599xv = new C209599xv();
            c209599xv.A02 = 6;
            c209599xv.A00 = 0.5d;
        }
        c209599xv.A01 = dDoubleValue;
        c209599xv.A03 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c209599xv;
    }
}
