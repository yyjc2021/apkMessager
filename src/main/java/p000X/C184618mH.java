package p000X;

import java.util.BitSet;

/* renamed from: X.8mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184618mH extends AbstractC88894Cm {
    public C41681s6 A00;
    public C184598mF A01;
    public final BitSet A02;
    public final String[] A03;

    public C184618mH(C41681s6 c41681s6, C184598mF c184598mF) {
        super(c184598mF, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "item", "theme"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c184598mF;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C184598mF A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
