package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3GF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3GF {
    public final C3BI A00;

    public C3GF(String str) {
        if (!str.equals("TTRCMPL")) {
            throw C18P.A0h(str);
        }
        C3BI c3bi = new C3BI();
        c3bi.A00 = C1Y9.A02;
        c3bi.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c3bi;
    }
}
