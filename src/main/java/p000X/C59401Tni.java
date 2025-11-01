package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Tni, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class C59401Tni implements InterfaceC89484Fk {
    public static final /* synthetic */ C59401Tni A00 = new C59401Tni();

    @Override // p000X.InterfaceC89484Fk
    public final Object AJE(C49Z c49z) {
        TDg tDg;
        TS2 ts2 = (TS2) c49z.A02(TS2.class);
        synchronized (AbstractC57060SdD.class) {
            C56691SRu c56691SRu = new C56691SRu();
            c56691SRu.A01 = "common";
            c56691SRu.A02 = true;
            c56691SRu.A00 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            SSQ ssq = AbstractC57060SdD.A00;
            if (ssq == null) {
                ssq = new SSQ();
                AbstractC57060SdD.A00 = ssq;
            }
            tDg = (TDg) ssq.A01(c56691SRu);
        }
        Sfs sfs = new Sfs();
        sfs.A01 = ts2;
        sfs.A00 = tDg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sfs;
    }
}
