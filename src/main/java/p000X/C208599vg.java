package p000X;

/* renamed from: X.9vg */
/* loaded from: classes5.dex */
public final class C208599vg {
    public final /* synthetic */ A5f A00;

    public C208599vg(A5f a5f) {
        this.A00 = a5f;
    }

    public void A00(C9YV c9yv) {
        A5f a5f;
        Integer num;
        C206819rQ c206819rQ = this.A00.A00;
        if (c206819rQ != null) {
            C137916d8 c137916d8 = c206819rQ.A01;
            if (c137916d8.A04 != null) {
                int iOrdinal = c9yv.ordinal();
                if (iOrdinal == 0 || iOrdinal == 3) {
                    C137916d8.A05(c206819rQ.A00, c137916d8, C0RG.A0C);
                    return;
                }
                if (iOrdinal == 1) {
                    A62 a62 = c137916d8.A05;
                    C24750yX.A0F(a62);
                    a62.A06();
                    a5f = c137916d8.A04;
                    C24750yX.A0F(a5f);
                    num = C0RG.A0C;
                } else if (iOrdinal != 2) {
                    if (iOrdinal == 4) {
                        c137916d8.A0G = C137916d8.A01(c206819rQ.A00, c137916d8, false) != null;
                        return;
                    }
                    return;
                } else {
                    A62 a622 = c137916d8.A05;
                    C24750yX.A0F(a622);
                    a622.A05();
                    a5f = c137916d8.A04;
                    C24750yX.A0F(a5f);
                    num = C0RG.A0N;
                }
                a5f.A04(num);
            }
        }
    }
}
