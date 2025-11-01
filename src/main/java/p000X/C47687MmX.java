package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.MmX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47687MmX {
    public final C48016Ms9 A00;

    public C47687MmX(String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C48016Ms9 c48016Ms9 = new C48016Ms9();
        c48016Ms9.A00 = C1Y9.A02;
        c48016Ms9.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c48016Ms9;
    }
}
