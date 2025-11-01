package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JTH {
    public C41829JpK A00;
    public C0M4 A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public JTH(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 1);
        this.A03 = C273518x.A00(67301);
        this.A04 = C273518x.A00(115091);
        this.A02 = AbstractC165607oQ.A0O();
        this.A00 = C41829JpK.A00;
        if (c41681s6.A0C == null) {
            throw AnonymousClass001.A0P("Android Context is required!");
        }
        this.A01 = AbstractC22354AkF.A0D();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
