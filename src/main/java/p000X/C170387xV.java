package p000X;

import java.util.BitSet;

/* renamed from: X.7xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170387xV extends AbstractC88894Cm {
    public C41681s6 A00;
    public C170377xU A01;
    public final BitSet A02;
    public final String[] A03;

    public C170387xV(C41681s6 c41681s6, C170377xU c170377xU) {
        super(c170377xU, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "message", "renderedMessage"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c170377xU;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
