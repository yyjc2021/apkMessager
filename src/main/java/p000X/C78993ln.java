package p000X;

import java.util.BitSet;

/* renamed from: X.3ln */
/* loaded from: classes3.dex */
public final class C78993ln extends AbstractC88894Cm {
    public C78983lm A00;
    public C41681s6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C78993ln(C78983lm c78983lm, C41681s6 c41681s6) {
        super(c78983lm, c41681s6, 0, 0);
        this.A03 = new String[]{"color", "diameter"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A00 = c78983lm;
        this.A01 = c41681s6;
        bitSet.clear();
    }

    public C78983lm A2O() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A00;
    }

    public void A2P(float f) {
        this.A00.A01 = super.A02.A01(f);
    }

    public void A2Q(float f) {
        this.A00.A03 = super.A02.A01(f);
        this.A02.set(1);
    }

    public void A2R(int i) {
        this.A00.A02 = i;
        this.A02.set(0);
    }

    public void A2S(int i) {
        this.A00.A02 = super.A02.A03(i);
        this.A02.set(0);
    }

    public void A2T(int i) {
        this.A00.A03 = super.A02.A05(i);
        this.A02.set(1);
    }
}
