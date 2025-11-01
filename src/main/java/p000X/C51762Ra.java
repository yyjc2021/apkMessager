package p000X;

import java.util.BitSet;

/* renamed from: X.2Ra */
/* loaded from: classes2.dex */
public final class C51762Ra extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2RZ A01;
    public final BitSet A02;
    public final String[] A03;

    public C51762Ra(C41681s6 c41681s6, C2RZ c2rz) {
        super(c2rz, c41681s6, 0, 0);
        this.A03 = new String[]{"color"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c2rz;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A0U(float f) {
        this.A01.A00 = f;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C2RZ A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A01 = i;
        this.A02.set(0);
    }

    public void A2Q(int i) {
        this.A01.A01 = super.A02.A03(i);
        this.A02.set(0);
    }
}
