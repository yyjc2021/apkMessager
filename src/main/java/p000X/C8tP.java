package p000X;

import java.util.BitSet;

/* renamed from: X.8tP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tP extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8tD A01;
    public final BitSet A02;
    public final String[] A03;

    public C8tP(C41681s6 c41681s6, C8tD c8tD) {
        super(c8tD, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        this.A02 = bitSetA1D;
        this.A01 = c8tD;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A01(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
