package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RZG implements InterfaceC55896Rrx {
    public final int A00;
    public final int A01;
    public final C55393Rh9 A02;

    public RZG(C55393Rh9 c55393Rh9, int i) {
        C24750yX.A0G(c55393Rh9, 1);
        this.A02 = c55393Rh9;
        this.A01 = i;
        int i2 = c55393Rh9.A00;
        this.A00 = i2;
        if (i2 < i) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("The maximum number of digits (", ") is less than the minimum number of digits (", ')', i2, i));
        }
    }

    @Override // p000X.InterfaceC55896Rrx
    public Rl4 AVZ() {
        C51173OlY c51173OlY = new C51173OlY(this.A02.A05, 32);
        RZV rzv = new RZV();
        rzv.A00 = c51173OlY;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rzv;
    }

    @Override // p000X.InterfaceC55896Rrx
    public /* bridge */ /* synthetic */ AbstractC52806Pti Aoh() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55896Rrx
    public QNR Cga() {
        Integer numValueOf = Integer.valueOf(this.A01);
        Integer numValueOf2 = Integer.valueOf(this.A00);
        C55393Rh9 c55393Rh9 = this.A02;
        return QTo.A00(numValueOf, numValueOf2, c55393Rh9.A03, c55393Rh9.A05, false);
    }
}
