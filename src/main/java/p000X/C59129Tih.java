package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tih, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59129Tih implements U8I {
    public static final C59129Tih A01;
    public static final C59129Tih A02;
    public U8G A00;

    static {
        C59126Tie c59126Tie = C59126Tie.A02;
        C59129Tih c59129Tih = new C59129Tih();
        c59129Tih.A00 = c59126Tie;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c59129Tih;
        C59126Tie c59126Tie2 = C59126Tie.A01;
        C59129Tih c59129Tih2 = new C59129Tih();
        c59129Tih2.A00 = c59126Tie2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c59129Tih2;
    }

    @Override // p000X.U8I
    public U8H BH2() {
        float fAVs = this.A00.AVs();
        C59127Tif c59127Tif = new C59127Tif();
        c59127Tif.A00 = fAVs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59127Tif;
    }
}
