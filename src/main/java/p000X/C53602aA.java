package p000X;

import java.util.BitSet;

/* renamed from: X.2aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53602aA extends AbstractC88894Cm {
    public C41681s6 A00;
    public C53592a9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C53602aA(C41681s6 c41681s6, C53592a9 c53592a9) {
        super(c53592a9, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "params"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c53592a9;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
