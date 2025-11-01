package p000X;

import java.util.BitSet;

/* renamed from: X.2Pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C51542Pz extends AbstractC88894Cm {
    public C51532Py A00;
    public C41681s6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C51542Pz(C51532Py c51532Py, C41681s6 c41681s6) {
        super(c51532Py, c41681s6, 0, 0);
        this.A03 = new String[]{"orientation"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A00 = c51532Py;
        this.A01 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C51532Py A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A00;
    }

    public void A2P(float f) {
        this.A00.A02 = super.A02.A01(f);
    }

    public void A2Q(int i) {
        this.A00.A00 = i;
    }

    public void A2R(int i) {
        this.A00.A01 = i;
        this.A02.set(0);
    }
}
