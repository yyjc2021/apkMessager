package p000X;

import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EEP extends AbstractC88894Cm {
    public C41681s6 A00;
    public EEQ A01;
    public final BitSet A02;
    public final String[] A03;

    public EEP(C41681s6 c41681s6, EEQ eeq) {
        super(eeq, c41681s6, 0, 0);
        this.A03 = new String[]{"callerContext", "fbUserSession", "photoUri"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        this.A02 = bitSetA1D;
        this.A01 = eeq;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public EEQ A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
