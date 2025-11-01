package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.AoD */
/* loaded from: classes6.dex */
public final class C22594AoD extends AbstractC88894Cm {
    public C22593AoC A00;
    public C41681s6 A01;
    public final BitSet A02;
    public final String[] A03;

    public C22594AoD(C22593AoC c22593AoC, C41681s6 c41681s6) {
        super(c22593AoC, c41681s6, 0, 0);
        this.A03 = new String[]{"color", "component", "cornerRadius", "roundedCorners"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A00 = c22593AoC;
        this.A01 = c41681s6;
        bitSet.clear();
    }

    public static C22593AoC A06(C22594AoD c22594AoD, C1GB c1gb) {
        c22594AoD.A2Y(c1gb);
        return c22594AoD.A2N();
    }

    public static void A07(C22594AoD c22594AoD, MigColorScheme migColorScheme) {
        c22594AoD.A2S(migColorScheme.BHB());
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C22593AoC A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A00;
    }

    public final void A2P() {
        A2W(15);
    }

    public void A2Q(float f) {
        this.A00.A01 = super.A02.A01(f);
    }

    public void A2R(float f) {
        this.A00.A03 = AbstractC22352AkD.A01(this, f);
        this.A02.set(2);
    }

    public void A2S(int i) {
        this.A00.A02 = i;
        this.A02.set(0);
    }

    public void A2T(int i) {
        this.A00.A02 = super.A02.A03(i);
        this.A02.set(0);
    }

    public void A2U(int i) {
        this.A00.A03 = i;
        this.A02.set(2);
    }

    public void A2V(int i) {
        this.A00.A03 = super.A02.A05(i);
        this.A02.set(2);
    }

    public void A2W(int i) {
        this.A00.A04 = i;
        this.A02.set(3);
    }

    public void A2X(AbstractC88894Cm abstractC88894Cm) {
        this.A00.A05 = abstractC88894Cm.A2N();
        this.A02.set(1);
    }

    public void A2Y(C1GB c1gb) {
        this.A00.A05 = c1gb == null ? null : c1gb.makeShallowCopy();
        this.A02.set(1);
    }
}
