package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZK extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25467Bx5 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165617oR.A1K(this, this.A02, this.A03);
        return this.A01;
    }

    public void A2O(int i) {
        this.A01.A01 = super.A02.A0A(i);
        this.A02.set(1);
    }

    public void A2P(int i) {
        this.A01.A02 = super.A02.A0A(i);
        this.A02.set(5);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2Q */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0A = z;
    }
}
