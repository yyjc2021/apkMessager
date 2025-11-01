package p000X;

import java.util.ArrayList;

/* loaded from: classes8.dex */
public abstract class JGA {
    public static void A00(HTZ htz) {
        InterfaceC44570Kyq interfaceC44570Kyq = htz.A01;
        if (interfaceC44570Kyq != null) {
            InterfaceC44570Kyq interfaceC44570Kyq2 = interfaceC44570Kyq;
            ArrayList arrayListA0q = null;
            while (true) {
                J95 j95Abx = interfaceC44570Kyq2.Abx();
                if (j95Abx != null) {
                    arrayListA0q = C18O.A0q(arrayListA0q);
                    arrayListA0q.add(j95Abx.A01);
                    interfaceC44570Kyq2 = j95Abx.A00;
                    if (interfaceC44570Kyq2 == null) {
                        break;
                    }
                } else if (arrayListA0q == null) {
                    return;
                }
            }
            String strA00 = C0EL.A00(C18O.A0j("\n", arrayListA0q, null), 2000);
            C24750yX.A0C(strA00);
            C19510oB.A06(AbstractC19630oQ.A52, strA00);
            String strAxA = interfaceC44570Kyq.AxA();
            if (strAxA != null) {
                C19510oB.A06(AbstractC19630oQ.A51, strAxA);
            }
        }
    }
}
