package p000X;

import java.util.BitSet;
import java.util.List;

/* renamed from: X.83P */
/* loaded from: classes5.dex */
public final class C83P extends AbstractC88894Cm {
    public C41681s6 A00;
    public C83O A01;
    public final BitSet A02;
    public final String[] A03;

    public C83P(C41681s6 c41681s6, C83O c83o) {
        super(c83o, c41681s6, 0, 0);
        this.A03 = new String[]{"items"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c83o;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C83O A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(float f) {
        this.A01.A00 = super.A02.A01(f);
    }

    public void A2Q(float f) {
        this.A01.A01 = super.A02.A01(f);
    }

    public void A2R(float f) {
        this.A01.A02 = super.A02.A01(f);
    }

    public void A2S(List list) {
        this.A01.A04 = list;
        this.A02.set(0);
    }
}
