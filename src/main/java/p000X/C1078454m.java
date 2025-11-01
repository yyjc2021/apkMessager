package p000X;

/* renamed from: X.54m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1078454m implements InterfaceC88784By {
    public final InterfaceC88784By A00;
    public final InterfaceC88784By A01;

    public C1078454m(InterfaceC88784By interfaceC88784By, InterfaceC88784By interfaceC88784By2) {
        this.A01 = interfaceC88784By;
        this.A00 = interfaceC88784By2;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, final C4Hb c4Hb) {
        this.A01.CjS(new C4L0(interfaceC877346o, c4Hb) { // from class: X.54o
            public C4Hb A00;

            {
                this.A00 = c4Hb;
            }

            @Override // p000X.C4EF
            public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
                C2CF c2cf = (C2CF) obj;
                C4Hb c4Hb2 = this.A00;
                C2CD c2cd = ((C46J) c4Hb2).A07;
                boolean z = (i & 1) == 1;
                boolean zA01 = AbstractC1078754p.A01(c2cd.A09, c2cf);
                if (c2cf != null && (zA01 || c2cd.A0K)) {
                    if (z && zA01) {
                        ((C4L0) this).A00.CHQ(c2cf, i);
                        return;
                    }
                    ((C4L0) this).A00.CHQ(c2cf, i & (-2));
                }
                if (!z || zA01 || c2cd.A03()) {
                    return;
                }
                if (c2cf != null) {
                    c2cf.close();
                }
                this.A01.A00.CjS(((C4L0) this).A00, c4Hb2);
            }

            @Override // p000X.C4EF
            public void A06(Throwable th) {
                this.A01.A00.CjS(((C4L0) this).A00, this.A00);
            }
        }, c4Hb);
    }
}
