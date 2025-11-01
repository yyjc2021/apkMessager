package com.facebook.quickpromotion.interstitialondemand;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C118915ip;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C48192Mvg;
import p000X.C70073Jb;
import p000X.MZ8;
import p000X.NOi;

/* loaded from: classes9.dex */
public final class QpBatchFetchAppJob {
    public final C273418w A00 = AbstractC93754aD.A0Q(16989);
    public final NOi A02 = new NOi();
    public final C48192Mvg A01 = (C48192Mvg) AbstractC272018e.A05(131664);

    public static final void A00(FbUserSession fbUserSession, QpBatchFetchAppJob qpBatchFetchAppJob, String str) {
        NOi nOi = qpBatchFetchAppJob.A02;
        NOi.A03(nOi, AbstractC10760Rg.A0Z("QpBatchFetchAppJob_", str), nOi.A00);
        if (((FbUserSessionImpl) fbUserSession).A04) {
            return;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(((MZ8) C273418w.A0D(qpBatchFetchAppJob.A00)).A01());
        if (C18N.A1X(C1CO.A08(), 36314854728213407L)) {
            C48192Mvg c48192Mvg = qpBatchFetchAppJob.A01;
            long jA06 = C18O.A06(C273418w.A0B(c48192Mvg.A03), C18O.A0K(c48192Mvg.A01.A01(), "com.facebook.interstitial.configuration.InterstitialConfigurationComponent"));
            C0M4 c0m4 = c48192Mvg.A02.A00;
            if (jA06 > C18P.A0F(c0m4) || C18P.A0F(c0m4) - jA06 > c48192Mvg.A00) {
                C24750yX.A0F(immutableListCopyOf);
                NOi.A01(nOi, immutableListCopyOf, "QpBatchFetchAppJob", nOi.A00);
                C24750yX.A0I(fbUserSession, immutableListCopyOf);
                C118915ip c118915ip = c48192Mvg.A07;
                C118915ip.A01(c118915ip, immutableListCopyOf, c118915ip.A00);
                NOi nOi2 = c48192Mvg.A06;
                NOi.A03(nOi2, "fetch_quick_promotions_for_controller", nOi2.A00);
                ((C70073Jb) C273418w.A0D(c48192Mvg.A04)).A00(fbUserSession, immutableListCopyOf, "QpBatchFetchAppJob");
            }
        }
    }
}
