package p000X;

import java.util.BitSet;

/* renamed from: X.6dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138116dT extends AbstractC88894Cm {
    public C41681s6 A00;
    public C77623j7 A01;
    public final BitSet A02;
    public final String[] A03;

    public C138116dT(C41681s6 c41681s6, C77623j7 c77623j7) {
        super(c77623j7, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "fragmentManager", "listener", "message", "needsUserRequestToLoad", "onLoadClickListener", "videoAttachmentData", "videoMessageContainer"};
        BitSet bitSet = new BitSet(8);
        this.A02 = bitSet;
        this.A01 = c77623j7;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C77623j7 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 8);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }
}
