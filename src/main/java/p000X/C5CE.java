package p000X;

import java.util.BitSet;

/* renamed from: X.5CE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CE extends AbstractC88894Cm {
    public C41681s6 A00;
    public C5CD A01;
    public final BitSet A02;
    public final String[] A03;

    public C5CE(C41681s6 c41681s6, C5CD c5cd) {
        super(c5cd, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "model"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c5cd;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A00(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
