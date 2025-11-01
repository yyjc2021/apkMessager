package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.FtF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33651FtF {
    public final C34046G1r A00;

    public C33651FtF(String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34046G1r c34046G1r = new C34046G1r();
        c34046G1r.A00 = C1Y9.A02;
        c34046G1r.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34046G1r;
    }
}
