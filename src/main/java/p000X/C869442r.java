package p000X;

import java.util.BitSet;

/* renamed from: X.42r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C869442r extends AbstractC88894Cm {
    public C41681s6 A00;
    public C869342q A01;
    public final BitSet A02;
    public final String[] A03;

    public C869442r(C41681s6 c41681s6, C869342q c869342q) {
        super(c869342q, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "contactDataRingColor", "disableInteractions", "fbUserSession", "montageBucketPreview", "montageListener", "threadTileViewData", "userId"};
        BitSet bitSet = new BitSet(8);
        this.A02 = bitSet;
        this.A01 = c869342q;
        this.A00 = c41681s6;
        bitSet.clear();
    }
}
