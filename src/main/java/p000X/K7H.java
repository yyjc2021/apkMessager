package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K7H implements InterfaceC44239KtL {
    public static final K7H A00 = new K7H();

    @Override // p000X.InterfaceC44239KtL
    public C40602JKt Cst(C41681s6 c41681s6, boolean z, boolean z2) {
        I0n i0n = new I0n(c41681s6);
        i0n.A03 = true;
        i0n.A02 = true;
        i0n.A01 = z2;
        i0n.A03 = z;
        i0n.A02 = false;
        i0n.A0p(false);
        AbstractC37931I1b.A02(i0n).A1B(2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C40602JKt c40602JKt = new C40602JKt();
        c40602JKt.A00 = i0n;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40602JKt;
    }
}
