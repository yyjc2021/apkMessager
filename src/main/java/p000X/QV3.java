package p000X;

import java.io.EOFException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QV3 {
    public static final C111905Mh A01 = C111905Mh.A01("ef");
    public static final C111905Mh A00 = C111905Mh.A01("ty", "v");

    public static C52361Plz A00(C111875Me c111875Me, C7BF c7bf) throws EOFException {
        C52361Plz c52361Plz = null;
        while (c7bf.A0Q()) {
            if (c7bf.A0D(A01) != 0) {
                c7bf.A0M();
                c7bf.A0N();
            } else {
                c7bf.A0I();
                while (c7bf.A0Q()) {
                    c7bf.A0J();
                    C52361Plz c52361Plz2 = null;
                    while (true) {
                        boolean z = false;
                        while (c7bf.A0Q()) {
                            int iA0D = c7bf.A0D(A00);
                            if (iA0D != 0) {
                                if (iA0D != 1) {
                                    c7bf.A0M();
                                } else if (z) {
                                    C5N0 c5n0A01 = AbstractC112015Ms.A01(c111875Me, c7bf, true);
                                    c52361Plz2 = new C52361Plz();
                                    c52361Plz2.A00 = c5n0A01;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                c7bf.A0N();
                            } else {
                                z = true;
                                if (c7bf.A0C() != 0) {
                                    break;
                                }
                            }
                        }
                    }
                    c7bf.A0L();
                    if (c52361Plz2 != null) {
                        c52361Plz = c52361Plz2;
                    }
                }
                c7bf.A0K();
            }
        }
        return c52361Plz;
    }
}
