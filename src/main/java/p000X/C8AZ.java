package p000X;

import java.util.BitSet;

/* renamed from: X.8AZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AZ extends AbstractC88894Cm {
    public C41681s6 A00;
    public C8AY A01;
    public final BitSet A02;
    public final String[] A03;

    public C8AZ(C41681s6 c41681s6, C8AY c8ay) {
        super(c8ay, c41681s6, 0, 0);
        this.A03 = new String[]{"text", "textColor"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c8ay;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 2);
        return this.A01;
    }
}
