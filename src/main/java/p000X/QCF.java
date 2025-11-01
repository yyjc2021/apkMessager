package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QCF {
    public static final PPD A00;

    static {
        try {
            C53534QMz c53534QMz = C53534QMz.A03;
            PPD ppd = new PPD();
            ppd.A00 = 64;
            ppd.A01 = c53534QMz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A00 = ppd;
        } catch (Exception e) {
            throw new C55170Rbj(e);
        }
    }
}
