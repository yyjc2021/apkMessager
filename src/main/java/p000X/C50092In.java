package p000X;

import java.util.BitSet;

/* renamed from: X.2In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50092In extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2IL A01;
    public final BitSet A02;
    public final String[] A03;

    public C50092In(C41681s6 c41681s6, C2IL c2il) {
        super(c2il, c41681s6, 0, 0);
        this.A03 = new String[]{"text"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c2il;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        C2IL c2il = this.A01;
        c2il.A0j = new C45441zC[]{c2il.A0X};
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return c2il;
    }
}
