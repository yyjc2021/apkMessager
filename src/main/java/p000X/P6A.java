package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P6A extends AbstractC52795PtV {
    public final /* synthetic */ InterfaceC55970RtT A00;

    public P6A(InterfaceC55970RtT interfaceC55970RtT, C0BN c0bn, C0BN c0bn2) {
        this.A00 = interfaceC55970RtT;
        boolean z = c0bn.element;
        boolean z2 = c0bn2.element;
        this.A04 = new C54542RAd();
        this.A05 = true;
        this.A06 = z;
        this.A07 = z2;
        this.A01 = -1.0d;
        this.A03 = Math.max(0L, 300L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
