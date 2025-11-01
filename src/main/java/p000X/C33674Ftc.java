package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Ftc */
/* loaded from: classes7.dex */
public final class C33674Ftc {
    public final C32656FTu A00;

    public C33674Ftc(String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32656FTu c32656FTu = new C32656FTu();
        c32656FTu.A00 = C1Y9.A02;
        c32656FTu.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32656FTu;
    }
}
