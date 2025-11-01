package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXA extends C46V {
    public static final String __redex_internal_original_name = "LithoRenderer$DoLayoutRunnable";
    public final int A00;
    public final /* synthetic */ C42500K9y A01;

    public IXA(C42500K9y c42500K9y, int i) {
        this.A01 = c42500K9y;
        this.A00 = i;
    }

    @Override // p000X.C46V
    public void A00() {
        int i;
        C2G5 c2g5;
        C2HB c2hb;
        C49502Gb c49502Gb;
        C42500K9y c42500K9y = this.A01;
        int i2 = this.A00;
        synchronized (c42500K9y) {
            i = c42500K9y.A01;
            c42500K9y.A01 = i + 1;
            c2g5 = c42500K9y.A0R;
            c2hb = c42500K9y.A0Q;
            c49502Gb = c42500K9y.A0S;
        }
        if (c2g5 == null || c49502Gb == null) {
            return;
        }
        boolean zEquals = c2g5.equals(c2hb != null ? c2hb.A0A : null);
        boolean zEquals2 = c49502Gb.equals(c2hb != null ? new C49502Gb(c2hb.A09.A04) : null);
        if (zEquals && zEquals2) {
            return;
        }
        int i3 = c42500K9y.A00;
        long j = c49502Gb.A00;
        IXC ixc = new IXC(i3, false);
        ixc.A00 = i;
        ixc.A03 = c2g5;
        ixc.A01 = j;
        ixc.A02 = c2hb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2HB c2hb2 = (C2HB) AbstractC465823e.A00(ixc, c42500K9y.A0H, c42500K9y.A0K, i2 != 1 ? 5 : 1).A00;
        if (c2hb2 != null) {
            c2hb2.A01();
            if (C42500K9y.A06(c2hb2, c42500K9y) && i2 == 5) {
                C42500K9y.A0T.Chm(new KUJ(c2hb2, c42500K9y), "StateUpdate");
            }
        }
    }
}
