package p000X;

import java.util.BitSet;

/* renamed from: X.85H, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85H extends AbstractC88894Cm {
    public C41681s6 A00;
    public C85G A01;
    public final BitSet A02;
    public final String[] A03;

    public C85H(C41681s6 c41681s6, C85G c85g) {
        super(c85g, c41681s6, 0, 0);
        this.A03 = new String[]{"actionHandler", "actions", "colorScheme", "eventPublisher", "fbUserSession", "message", "threadKey"};
        BitSet bitSet = new BitSet(7);
        this.A02 = bitSet;
        this.A01 = c85g;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 7);
        return this.A01;
    }
}
