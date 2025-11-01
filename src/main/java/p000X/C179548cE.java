package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import java.util.BitSet;

/* renamed from: X.8cE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179548cE extends AbstractC88894Cm {
    public C41681s6 A00;
    public C179538cD A01;
    public final BitSet A02;
    public final String[] A03;

    public C179548cE(C41681s6 c41681s6, C179538cD c179538cD) {
        super(c179538cD, c41681s6, 0, 0);
        this.A03 = new String[]{"color", "corners"};
        BitSet bitSet = new BitSet(2);
        this.A02 = bitSet;
        this.A01 = c179538cD;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public static C179548cE A06(C41681s6 c41681s6, MigColorScheme migColorScheme, int i) {
        C179548cE c179548cE = new C179548cE(c41681s6, new C179538cD());
        c179548cE.A2P(migColorScheme.Az7());
        c179548cE.A01.A03 = ((AbstractC88894Cm) c179548cE).A02.A03(C01872._name_removed__res_0x7f1802dc);
        C1289965x c1289965x = new C1289965x();
        c1289965x.A00(i);
        c179548cE.A2Q(new C1290065y(c1289965x));
        c179548cE.A0R();
        c179548cE.A0Q();
        return c179548cE;
    }

    public static C179548cE A07(C41681s6 c41681s6, int[] iArr, int i) {
        C179548cE c179548cE = new C179548cE(c41681s6, new C179538cD());
        c179548cE.A2P(i);
        c179548cE.A01.A04 = new C21060A0n(C0RG.A00, iArr);
        return c179548cE;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C179538cD A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A01 = i;
        this.A02.set(0);
    }

    public void A2Q(C1290065y c1290065y) {
        this.A01.A05 = c1290065y;
        this.A02.set(1);
    }
}
