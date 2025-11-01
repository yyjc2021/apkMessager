package p000X;

import java.io.EOFException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QV2 {
    public static final C111905Mh A01 = C111905Mh.A01("a");
    public static final C111905Mh A00 = C111905Mh.A01("fc", "sc", "sw", "t");

    public static C52582Ppp A00(C111875Me c111875Me, C7BF c7bf) throws EOFException {
        c7bf.A0J();
        C52582Ppp c52582Ppp = null;
        while (c7bf.A0Q()) {
            if (c7bf.A0D(A01) != 0) {
                c7bf.A0M();
                c7bf.A0N();
            } else {
                c7bf.A0J();
                C5NN c5nnA00 = null;
                C5NN c5nnA002 = null;
                C5N0 c5n0A01 = null;
                C5N0 c5n0A012 = null;
                while (c7bf.A0Q()) {
                    int iA0D = c7bf.A0D(A00);
                    if (iA0D == 0) {
                        c5nnA00 = AbstractC112015Ms.A00(c111875Me, c7bf);
                    } else if (iA0D == 1) {
                        c5nnA002 = AbstractC112015Ms.A00(c111875Me, c7bf);
                    } else if (iA0D == 2) {
                        c5n0A01 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                    } else if (iA0D != 3) {
                        c7bf.A0M();
                        c7bf.A0N();
                    } else {
                        c5n0A012 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                    }
                }
                c7bf.A0L();
                c52582Ppp = new C52582Ppp();
                c52582Ppp.A00 = c5nnA00;
                c52582Ppp.A01 = c5nnA002;
                c52582Ppp.A02 = c5n0A01;
                c52582Ppp.A03 = c5n0A012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        c7bf.A0L();
        if (c52582Ppp != null) {
            return c52582Ppp;
        }
        C52582Ppp c52582Ppp2 = new C52582Ppp();
        c52582Ppp2.A00 = null;
        c52582Ppp2.A01 = null;
        c52582Ppp2.A02 = null;
        c52582Ppp2.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52582Ppp2;
    }
}
