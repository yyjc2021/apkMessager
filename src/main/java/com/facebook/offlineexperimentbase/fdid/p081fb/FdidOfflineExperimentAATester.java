package com.facebook.offlineexperimentbase.fdid.p081fb;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.C0M4;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C271918d;
import p000X.C7LT;
import p000X.MIB;
import p000X.N2H;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class FdidOfflineExperimentAATester {
    public final C0M4 A00 = C271918d.A00(131830);

    public void A00() {
        C18O.A0C().A02();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36316667201989939L)) {
            boolean zAcD = mobileConfigUnsafeContext.AcD(C1DO.A0A, 36316667202055476L);
            C7LT c7lt = new C7LT(MIB.AA_TEST_EXPERIMENT);
            c7lt.A00 = zAcD;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((N2H) this.A00.get()).A00(c7lt);
        }
    }
}
