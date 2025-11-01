package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class DUV implements InterfaceC55700Rn1 {
    public InterfaceC880948m A00;
    public final long A01;
    public final InterfaceC55700Rn1 A02;
    public final AtomicBoolean A03;
    public final C4D0 A04;
    public final InterfaceC12030Wt A05;

    public DUV(InterfaceC55700Rn1 interfaceC55700Rn1, long j) {
        C43081up c43081upA02 = AbstractC42831uN.A02(AbstractC42501to.A00);
        C24750yX.A0G(c43081upA02, 3);
        this.A01 = j;
        this.A02 = interfaceC55700Rn1;
        this.A04 = c43081upA02;
        this.A05 = C0Am.A00(C0RG.A00, 1, 0);
        this.A03 = new AtomicBoolean(true);
    }

    @Override // p000X.InterfaceC55700Rn1
    public void DJi() {
        if (this.A03.getAndSet(false)) {
            this.A05.DG3(C0Es.A00);
        }
    }
}
