package p000X;

import android.app.Activity;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mbk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47066Mbk {
    public static final MTP A00(NG9 ng9, AbstractC48413N3w abstractC48413N3w) {
        Activity activityA04 = C0DE.A04(ng9.A00);
        if (activityA04 == null) {
            NHD.A02(ng9.A0N, "Cannot launch FDSBottomSheet, activity is null");
            return null;
        }
        C41892JrD c41892JrDA00 = AbstractC47067Mbl.A00(activityA04, abstractC48413N3w);
        MTP mtp = new MTP();
        mtp.A01 = abstractC48413N3w;
        mtp.A03 = new C06E();
        abstractC48413N3w.A00 = mtp;
        mtp.A02 = c41892JrDA00;
        mtp.A00 = activityA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mtp;
    }
}
