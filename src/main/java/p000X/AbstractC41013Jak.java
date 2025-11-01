package p000X;

import java.util.BitSet;

/* renamed from: X.Jak, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41013Jak {
    public static final AbstractC88894Cm A00(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, String str) {
        C24750yX.A0H(c41681s6, 0, str);
        if (abstractC88894Cm != null) {
            AbstractC165607oQ.A1O(c41681s6);
            if (AbstractC28731Ga.A00) {
                IGT igtA05 = C38658ITz.A05(c41681s6);
                igtA05.A00.A00 = abstractC88894Cm.A2N();
                BitSet bitSet = igtA05.A02;
                bitSet.set(0);
                igtA05.A00.A01 = str;
                bitSet.set(1);
                return igtA05;
            }
        }
        return abstractC88894Cm;
    }

    public static final C1GB A01(C1GB c1gb, C41681s6 c41681s6, String str) {
        if (c1gb != null) {
            AbstractC165607oQ.A1O(c41681s6);
            if (AbstractC28731Ga.A00) {
                IGT igtA05 = C38658ITz.A05(c41681s6);
                igtA05.A00.A00 = c1gb.makeShallowCopy();
                BitSet bitSet = igtA05.A02;
                bitSet.set(0);
                igtA05.A00.A01 = str;
                bitSet.set(1);
                AbstractC88894Cm.A00(bitSet, igtA05.A03);
                igtA05.A0D();
                return igtA05.A00;
            }
        }
        return c1gb;
    }
}
