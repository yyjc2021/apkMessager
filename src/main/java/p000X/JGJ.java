package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGJ {
    public static JGJ A00(C49D c49d, int i) {
        if (i == 0) {
            return C39390IoG.A00;
        }
        String strA08 = AbstractC480029j.A08(c49d, 2132019592);
        C39389IoF c39389IoF = new C39389IoF();
        c39389IoF.A00 = strA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39389IoF;
    }
}
