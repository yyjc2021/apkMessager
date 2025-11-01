package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Ftv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33693Ftv {
    public final FTv A00;

    public C33693Ftv(String str) {
        if (!str.equals("TincanGif")) {
            throw C18P.A0h(str);
        }
        FTv fTv = new FTv();
        fTv.A00 = C1Y9.A02;
        fTv.A01 = C1YE.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = fTv;
    }
}
