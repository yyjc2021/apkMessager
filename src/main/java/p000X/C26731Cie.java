package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Cie, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26731Cie {
    public final C26104CRx A00;

    public C26731Cie(String str) {
        if (!str.equals("TeePluginImplementations")) {
            throw C18P.A0h(str);
        }
        C26104CRx c26104CRx = new C26104CRx();
        c26104CRx.A00 = C1Y9.A02;
        c26104CRx.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c26104CRx;
    }
}
