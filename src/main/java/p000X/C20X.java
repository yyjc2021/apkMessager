package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.20X, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20X {
    public C459220a A00;
    public C459220a A01;
    public C459220a A02;
    public C459220a A03;
    public C459220a A04;
    public C459220a A05;
    public final C42131sw A06;

    public C20X(C42131sw c42131sw) {
        this.A06 = c42131sw;
    }

    public void A00() {
        if (this.A01 != null) {
            throw AnonymousClass001.A0P("End to end test processing has already been enabled on this coordinator");
        }
        C42131sw c42131sw = this.A06;
        C24750yX.A0G(c42131sw, 1);
        C35R c35r = new C35R();
        c35r.A01 = c42131sw;
        c35r.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c42131sw.A0C(c35r);
    }
}
