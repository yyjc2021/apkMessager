package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZ8 extends AbstractC88894Cm {
    public C25471Bx9 A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25471Bx9 A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(float f) {
        this.A00.A01 = AbstractC22352AkD.A01(this, f);
    }

    public void A2Q(float f) {
        this.A00.A00 = f;
        this.A02.set(0);
    }
}
