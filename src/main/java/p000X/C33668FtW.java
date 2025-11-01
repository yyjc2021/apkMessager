package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.FtW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33668FtW {
    public final C32655FTs A00;

    public C33668FtW(String str) {
        if (!str.equals("EntryPoint")) {
            throw C18P.A0h(str);
        }
        C32655FTs c32655FTs = new C32655FTs();
        c32655FTs.A00 = C1Y9.A02;
        c32655FTs.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32655FTs;
    }
}
