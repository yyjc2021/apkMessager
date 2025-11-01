package p000X;

import java.util.BitSet;

/* renamed from: X.Lrn */
/* loaded from: classes9.dex */
public final class C46133Lrn extends AbstractC88894Cm {
    public C41681s6 A00;
    public C46157LsS A01;
    public BitSet A02;
    public String[] A03;

    public static C46157LsS A06(C46133Lrn c46133Lrn) {
        AbstractC88894Cm.A01(c46133Lrn.A02, c46133Lrn.A03);
        c46133Lrn.A0D();
        return c46133Lrn.A01;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(int i) {
        this.A01.A05 = super.A02.A0C(i);
    }

    public void A2P(C47923MqY c47923MqY) {
        this.A01.A03 = c47923MqY;
        this.A02.set(0);
    }
}
