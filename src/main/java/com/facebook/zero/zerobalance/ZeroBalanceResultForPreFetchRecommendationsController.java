package com.facebook.zero.zerobalance;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C271918d;
import p000X.C28051Cd;
import p000X.C28991He;
import p000X.C45K;
import p000X.C48c;
import p000X.EnumC57432hl;
import p000X.H71;
import p000X.InterfaceC17960lN;
import p000X.TG1;

/* loaded from: classes4.dex */
public final class ZeroBalanceResultForPreFetchRecommendationsController implements C45K {
    public final C0M4 A00 = new C271918d(FbInjector.A00(), 49548);
    public final C0M4 A02 = AbstractC93744aC.A0H();
    public final C0M4 A03 = AbstractC93744aC.A0F();
    public final C0M4 A01 = C271918d.A00(163977);

    public static void A00(ZeroBalanceResultForPreFetchRecommendationsController zeroBalanceResultForPreFetchRecommendationsController, int i) {
        long jA0D = C18P.A0D(zeroBalanceResultForPreFetchRecommendationsController.A02);
        C48c c48cA0V = C18P.A0V(zeroBalanceResultForPreFetchRecommendationsController.A03);
        c48cA0V.CkB(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0d), jA0D);
        c48cA0V.Ck8(C18N.A0T(((C28991He) AbstractC272018e.A05(69206)).A0c), i);
        c48cA0V.commit();
    }

    public static boolean A01(ZeroBalanceResultForPreFetchRecommendationsController zeroBalanceResultForPreFetchRecommendationsController) {
        C0M4 c0m4 = zeroBalanceResultForPreFetchRecommendationsController.A03;
        return ((InterfaceC17960lN) zeroBalanceResultForPreFetchRecommendationsController.A02.get()).now() < ((FbSharedPreferences) c0m4.get()).AxM((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0d.getValue(), Long.MIN_VALUE) + ((long) (((FbSharedPreferences) c0m4.get()).Atr((C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0c.getValue(), 0) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
    }

    @Override // p000X.C45K
    public void onDetectionFinished(EnumC57432hl enumC57432hl, String str, Context context) {
        boolean zEquals = enumC57432hl.equals(EnumC57432hl.FULL_BALANCE);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320631456809586L);
        boolean zA01 = A01(this);
        if (zEquals || !zA1X || zA01) {
            return;
        }
        ((TG1) this.A01.get()).A01(fbUserSessionA0N, new H71(fbUserSessionA0N, this, "ZERO_BALANCE_DETECTED"), "prefetch_recommendations");
    }
}
