package p000X;

import java.util.BitSet;

/* renamed from: X.7vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168977vA extends AbstractC88894Cm {
    public C41681s6 A00;
    public C168967v9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C168977vA(C41681s6 c41681s6, C168967v9 c168967v9) {
        super(c168967v9, c41681s6, 0, 0);
        this.A03 = new String[]{"emoji", "icon", "iconColor"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c168967v9;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A27(Object obj) {
        super.A27(obj);
        this.A01.A05 = obj;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }
}
