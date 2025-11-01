package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.LUi */
/* loaded from: classes9.dex */
public final class C45166LUi extends AbstractC48413N3w {
    public final NG9 A00;
    public final C1GB A01;
    public final Integer A02;

    public C45166LUi(NG9 ng9, Integer num) {
        C18P.A1I(ng9, num);
        this.A00 = ng9;
        this.A02 = num;
        HTW htw = new HTW(this, 15);
        C50367OOd c50367OOdA01 = C50367OOd.A01(this, 33);
        C46136Lrq c46136Lrq = new C46136Lrq();
        c46136Lrq.A00 = ng9;
        c46136Lrq.A02 = htw;
        c46136Lrq.A01 = c50367OOdA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c46136Lrq;
    }
}
