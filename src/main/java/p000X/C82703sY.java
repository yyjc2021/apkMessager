package p000X;

/* renamed from: X.3sY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82703sY implements InterfaceC88784By {
    public final InterfaceC88784By A00;

    public C82703sY(InterfaceC88784By interfaceC88784By) {
        this.A00 = interfaceC88784By;
    }

    @Override // p000X.InterfaceC88784By
    public void CjS(final InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
        this.A00.CjS(new C4L0(interfaceC877346o) { // from class: X.4aQ
            @Override // p000X.C4EF
            public void A05(Object obj, int i) {
                if ((i & 1) == 1) {
                    ((C4L0) this).A00.CHQ(null, i);
                }
            }
        }, c4Hb);
    }
}
