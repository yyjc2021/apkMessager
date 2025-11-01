package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MhH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47386MhH {
    public static final O0R A00(int i) {
        String strA03 = C1S2.A03(i);
        if (strA03 == null || strA03.length() == 0) {
            throw AnonymousClass001.A0P("Empty label");
        }
        C1S7 c1s7A01 = C1S2.A01(i);
        long j = c1s7A01 == null ? 0L : c1s7A01.A00 / 86400;
        O0R o0r = new O0R();
        o0r.A02 = strA03;
        o0r.A00 = (int) j;
        o0r.A01 = 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o0r;
    }
}
