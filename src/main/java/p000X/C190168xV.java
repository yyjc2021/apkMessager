package p000X;

import java.util.BitSet;

/* renamed from: X.8xV */
/* loaded from: classes5.dex */
public final class C190168xV extends AbstractC88894Cm {
    public C41681s6 A00;
    public C190158xU A01;
    public final BitSet A02;
    public final String[] A03;

    public C190168xV(C41681s6 c41681s6, C190158xU c190158xU) {
        super(c190158xU, c41681s6, 0, 0);
        this.A03 = new String[]{"accessibilityResId", "colorScheme", "fbUserSession", "iconClickHandler", "labelResId", "migButtonIconName"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        this.A02 = bitSetA1D;
        this.A01 = c190158xU;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        AbstractC165627oS.A1F(this, this.A02, this.A03, 6);
        return this.A01;
    }

    public void A2O(int i) {
        this.A01.A00 = i;
        this.A02.set(0);
    }

    public void A2P(int i) {
        this.A01.A01 = i;
        this.A02.set(4);
    }

    public void A2Q(EnumC34141dR enumC34141dR) {
        this.A01.A05 = enumC34141dR;
        this.A02.set(5);
    }
}
