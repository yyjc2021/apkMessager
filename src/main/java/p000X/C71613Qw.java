package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.3Qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71613Qw implements InterfaceC88784By {
    public InterfaceC88784By A00;

    public C71613Qw(InterfaceC88784By interfaceC88784By) {
        C24750yX.A0G(interfaceC88784By, 1);
        this.A00 = interfaceC88784By;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        C24750yX.A0I(interfaceC877346o, c4Hb);
        this.A00.CjS(new C4L0(interfaceC877346o) { // from class: X.32U
            @Override // p000X.C4EF
            public /* bridge */ /* synthetic */ void A05(Object obj, int i) {
                C2CF c2cf = (C2CF) obj;
                C2D2 c2d2A02 = null;
                if (c2cf != null) {
                    try {
                        if (c2cf.A09()) {
                            c2d2A02 = C2D2.A02(c2cf.A0C);
                        }
                    } finally {
                        C2D2.A04(c2d2A02);
                    }
                }
                ((C4L0) this).A00.CHQ(c2d2A02, i);
            }
        }, c4Hb);
    }
}
