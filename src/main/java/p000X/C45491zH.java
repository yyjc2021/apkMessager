package p000X;

import java.util.BitSet;

/* renamed from: X.1zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45491zH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C45431zB A01;
    public final BitSet A02;
    public final String[] A03;

    public C45491zH(C41681s6 c41681s6, C45431zB c45431zB) {
        super(c45431zB, c41681s6, 0, 0);
        this.A03 = new String[]{"buttons", "clickListener", "colorScheme", "fbUserSession", "fragmentManager", "shadow"};
        BitSet bitSet = new BitSet(6);
        this.A02 = bitSet;
        this.A01 = c45431zB;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C45431zB A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 6);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
