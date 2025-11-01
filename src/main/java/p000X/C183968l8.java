package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.8l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183968l8 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C183958l7 A01;
    public final BitSet A02;
    public final String[] A03;

    public C183968l8(C41681s6 c41681s6, C183958l7 c183958l7) {
        super(c183958l7, c41681s6, 0, 0);
        this.A03 = new String[]{"progressBarSize", "rowHeight"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c183958l7;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C183958l7 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
