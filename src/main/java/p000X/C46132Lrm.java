package p000X;

import java.util.BitSet;

/* renamed from: X.Lrm */
/* loaded from: classes9.dex */
public final class C46132Lrm extends AbstractC88894Cm {
    public C41681s6 A00;
    public LsC A01;
    public BitSet A02;
    public String[] A03;

    public static void A06(C26u c26u, C46132Lrm c46132Lrm) {
        AbstractC88894Cm.A03(c46132Lrm.A02, c46132Lrm.A03);
        c46132Lrm.A0D();
        c26u.A2P(c46132Lrm.A01);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2O(int i) {
        this.A01.A02 = super.A02.A0C(i);
        this.A02.set(2);
    }
}
