package p000X;

import java.util.BitSet;

/* renamed from: X.2HW */
/* loaded from: classes2.dex */
public final class C2HW extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2HO A01;
    public final BitSet A02;
    public final String[] A03;

    public C2HW(C41681s6 c41681s6, C2HO c2ho) {
        super(c2ho, c41681s6, 0, 0);
        this.A03 = new String[]{"text", "textColor"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c2ho;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C2HO A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A0F = i;
        this.A02.set(1);
    }

    public void A2Q(CharSequence charSequence) {
        this.A01.A0R = charSequence;
        this.A02.set(0);
    }
}
