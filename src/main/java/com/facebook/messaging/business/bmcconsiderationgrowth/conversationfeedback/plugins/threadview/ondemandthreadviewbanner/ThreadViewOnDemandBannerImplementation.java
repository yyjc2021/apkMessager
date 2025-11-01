package com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.plugins.threadview.ondemandthreadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes9.dex */
public final class ThreadViewOnDemandBannerImplementation {
    public static int A05 = -1;
    public static String A06 = "";
    public static InterstitialTrigger A07;
    public static InterstitialTriggerContext A08;
    public static boolean A09;
    public int A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;

    public ThreadViewOnDemandBannerImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A04 = C273318u.A00(448);
    }
}
