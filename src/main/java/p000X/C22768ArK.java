package p000X;

import java.util.BitSet;

/* renamed from: X.ArK */
/* loaded from: classes6.dex */
public final class C22768ArK extends AbstractC88894Cm {
    public C41681s6 A00;
    public C22769ArL A01;
    public final BitSet A02;
    public final String[] A03;

    public C22768ArK(C41681s6 c41681s6, C22769ArL c22769ArL) {
        super(c22769ArL, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "cornerRadiusDip", "fbUserSession", "heightPropDip", "normalColor", "normalTextColor", "text", "textSize", "typeface"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(9);
        this.A02 = bitSetA1D;
        this.A01 = c22769ArL;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 9);
        return this.A01;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0I = z;
    }
}
