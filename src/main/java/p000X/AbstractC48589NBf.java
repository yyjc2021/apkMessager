package p000X;

import android.util.Patterns;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.NBf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48589NBf {
    public static final MXL A00;
    public static final MXL A01;

    static {
        MXL mxl = new MXL();
        mxl.A00 = 32;
        mxl.A01 = AbstractC22352AkD.A0s(32);
        mxl.A02 = new ReentrantReadWriteLock();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = mxl;
        MXL mxl2 = new MXL();
        mxl2.A00 = 128;
        mxl2.A01 = AbstractC22352AkD.A0s(128);
        mxl2.A02 = new ReentrantReadWriteLock();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = mxl2;
    }

    public static final void A00(MG0 mg0, Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            int iA02 = AbstractC44810L6p.A02(strA0h, 0);
            if (iA02 != 0) {
                if (iA02 > 25) {
                    A00.A00(mg0, strA0h);
                }
                Iterator it2 = C18O.A0w(strA0h, " ", 0).iterator();
                while (it2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(it2);
                    if (C18O.A1V(strA0h2, Patterns.WEB_URL) || C18O.A1V(strA0h2, Patterns.EMAIL_ADDRESS)) {
                        A01.A00(mg0, strA0h2);
                    }
                }
            }
        }
    }
}
