package p000X;

import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZJ extends AbstractC88894Cm {
    public C25379Bvf A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C25379Bvf A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        A0D();
        return this.A00;
    }

    public void A2P(float f) {
        this.A00.A00 = AbstractC22352AkD.A01(this, f);
    }

    public void A2Q(D50 d50) {
        this.A00.A01 = d50;
        this.A02.set(0);
    }

    public void A2R(EnumC25909CJh enumC25909CJh) {
        this.A00.A02 = enumC25909CJh;
        this.A02.set(1);
    }
}
