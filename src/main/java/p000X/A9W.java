package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A9W implements InterfaceC21928Acm {
    public final C200009cx A00;
    public final C200899g2 A01;
    public final C190628yJ A02;
    public final AHN A03;

    public A9W(C200899g2 c200899g2, C190628yJ c190628yJ) {
        AFL afl = new AFL(this);
        C200009cx c200009cx = new C200009cx();
        c200009cx.A01 = afl;
        c200009cx.A00 = AbstractC204439n2.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c200009cx;
        this.A03 = new AHN();
        this.A01 = c200899g2;
        this.A02 = c190628yJ;
    }

    @Override // p000X.InterfaceC21928Acm
    public void CM9(C21139A9v c21139A9v) {
        C190628yJ c190628yJ = this.A02;
        if (c190628yJ != null) {
            QXQ qxq = (QXQ) c21139A9v.get();
            if (qxq != null) {
                c190628yJ.A02 = qxq.A07;
            }
            if (c190628yJ.A0M) {
                if (c190628yJ.A0A.get() <= 0) {
                    c190628yJ.A00++;
                    return;
                }
                C190628yJ.A00(c190628yJ);
            }
        }
        AHN ahn = this.A03;
        ahn.A00 = c21139A9v;
        this.A01.A00(ahn);
        ahn.A00 = null;
    }
}
