package p000X;

import java.util.BitSet;

/* renamed from: X.8qs */
/* loaded from: classes5.dex */
public final class C186948qs extends AbstractC88894Cm {
    public C41681s6 A00;
    public C196959Po A01;
    public BitSet A02;
    public String[] A03;

    public static void A06(C186948qs c186948qs, BitSet bitSet, int i) {
        bitSet.set(i);
        c186948qs.A0R();
        c186948qs.A0Q();
        AbstractC88894Cm.A03(c186948qs.A02, c186948qs.A03);
        c186948qs.A0D();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }
}
