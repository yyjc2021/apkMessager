package p000X;

import java.util.BitSet;

/* renamed from: X.6rV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145936rV extends AbstractC88894Cm {
    public C41681s6 A00;
    public C145926rU A01;
    public final BitSet A02;
    public final String[] A03;

    public C145936rV(C41681s6 c41681s6, C145926rU c145926rU) {
        super(c145926rU, c41681s6, 0, 0);
        this.A03 = new String[]{"component", "lifecycleEventAdapter", "props"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c145926rU;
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
