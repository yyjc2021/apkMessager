package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.FtY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33670FtY {
    public final FTt A00;

    public C33670FtY(String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        FTt fTt = new FTt();
        fTt.A00 = C1Y9.A02;
        fTt.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = fTt;
    }
}
