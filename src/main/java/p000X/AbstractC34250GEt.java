package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.GEt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34250GEt {
    public static final FX5 A00(String str) {
        FX5 fx5 = new FX5();
        fx5.A01 = str;
        fx5.A02 = true;
        fx5.A00 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fx5;
    }

    public static void A01(GRV grv, Object obj, long j) {
        grv.A03(obj, A00(String.valueOf(j)));
    }
}
