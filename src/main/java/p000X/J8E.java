package p000X;

/* loaded from: classes8.dex */
public abstract class J8E {
    public int A00;
    public C4Ln A01;

    public long A00() {
        C2HB c2hb = ((C38754IXr) this).A00.A0Q;
        if (c2hb == null) {
            return C2HK.A01;
        }
        C2I8 c2i8 = c2hb.A09;
        return C2HJ.A00(c2i8.A03, c2i8.A00);
    }

    public void A01(long j) {
        boolean z;
        C49502Gb c49502Gb;
        C38754IXr c38754IXr = (C38754IXr) this;
        C42500K9y c42500K9y = c38754IXr.A00;
        C1GB c1gbAfI = ((J8E) c38754IXr).A01.AfI();
        C24750yX.A0G(c1gbAfI, 0);
        synchronized (c42500K9y) {
            z = true;
            if (!C82753sd.A05(c42500K9y.A0P, c1gbAfI, true) || (c49502Gb = c42500K9y.A0S) == null || c49502Gb.A00 != j) {
                z = false;
                c42500K9y.A0P = c1gbAfI;
                c42500K9y.A0S = new C49502Gb(j);
            }
        }
        if (z) {
            return;
        }
        C42500K9y.A05(c42500K9y, 1);
        C42500K9y.A04(c42500K9y, 1);
    }
}
