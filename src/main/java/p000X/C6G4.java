package p000X;

import java.util.BitSet;

/* renamed from: X.6G4 */
/* loaded from: classes4.dex */
public final class C6G4 extends AbstractC88894Cm {
    public C41681s6 A00;
    public C6G3 A01;
    public final BitSet A02;
    public final String[] A03;

    public C6G4(C41681s6 c41681s6, C6G3 c6g3) {
        super(c6g3, c41681s6, 0, 0);
        this.A03 = new String[]{"content"};
        BitSet bitSet = new BitSet(1);
        this.A02 = bitSet;
        this.A01 = c6g3;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C6G3 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 1);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public final void A2P() {
        A2X(Integer.MIN_VALUE);
    }

    public final void A2Q() {
        A2b(50331648);
    }

    public final void A2R() {
        A2c(922746880);
    }

    public void A2S(float f) {
        this.A01.A00 = super.A02.A01(f);
    }

    public void A2T(float f) {
        this.A01.A00 = f;
    }

    public void A2U(float f) {
        this.A01.A01 = super.A02.A01(f);
    }

    public void A2V(float f) {
        this.A01.A01 = f;
    }

    public void A2W(int i) {
        this.A01.A03 = i;
    }

    public void A2X(int i) {
        this.A01.A04 = i;
    }

    public void A2Y(int i) {
        this.A01.A00 = super.A02.A05(i);
    }

    public void A2Z(int i) {
        this.A01.A01 = super.A02.A05(i);
    }

    public void A2a(int i) {
        this.A01.A05 = i;
    }

    public void A2b(int i) {
        this.A01.A06 = i;
    }

    public void A2c(int i) {
        this.A01.A07 = i;
    }

    public void A2d(C1GB c1gb) {
        this.A01.A0A = c1gb == null ? null : c1gb.makeShallowCopy();
        this.A02.set(0);
    }

    public void A2e(boolean z) {
        this.A01.A0D = z;
    }

    public void A2f(boolean z) {
        this.A01.A0E = z;
    }

    public void A2g(boolean z) {
        this.A01.A0F = z;
    }

    public void A2h(boolean z) {
        this.A01.A0G = z;
    }

    public void A2i(boolean z) {
        this.A01.A0H = z;
    }
}
