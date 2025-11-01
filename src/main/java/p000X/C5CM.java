package p000X;

import java.util.BitSet;

/* renamed from: X.5CM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CM extends AbstractC88894Cm {
    public C41681s6 A00;
    public C5CL A01;
    public final BitSet A02;
    public final String[] A03;

    public C5CM(C41681s6 c41681s6, C5CL c5cl) {
        super(c5cl, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "model"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c5cl;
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
