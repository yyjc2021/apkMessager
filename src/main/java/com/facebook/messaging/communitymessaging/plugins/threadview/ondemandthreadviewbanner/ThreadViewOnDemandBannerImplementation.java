package com.facebook.messaging.communitymessaging.plugins.threadview.ondemandthreadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.concurrent.Future;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C1289065j;
import p000X.C1Y5;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44907LBm;
import p000X.C44913LBv;
import p000X.C49612NrR;
import p000X.ECF;
import p000X.LC1;
import p000X.OTw;

/* loaded from: classes9.dex */
public final class ThreadViewOnDemandBannerImplementation {
    public static InterstitialTrigger A0B;
    public static InterstitialTriggerContext A0C;
    public static ThreadSummary A0D;
    public static LC1 A0E;
    public static QuickPromotionDefinition A0F;
    public Future A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C44913LBv A07;
    public final OTw A08;
    public final AbstractC90674Kz A09;
    public final ThreadKey A0A;

    public ThreadViewOnDemandBannerImplementation(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        AbstractC93764aE.A0k(1, context, abstractC90674Kz, fbUserSession);
        this.A02 = context;
        this.A0A = threadKey;
        this.A09 = abstractC90674Kz;
        this.A03 = fbUserSession;
        this.A07 = new C44913LBv((C44907LBm) C1Y5.A00("com_facebook_messaging_quickpromotion_plugins_interfaces_threadviewtrigger_ThreadViewQpTriggerInterfaceSpec", "All", new Object[]{context, threadKey, abstractC90674Kz, fbUserSession}));
        this.A08 = new C49612NrR(this);
        this.A06 = C273318u.A00(448);
        this.A05 = ECF.A0Z();
        this.A04 = AbstractC93734aB.A0W();
    }

    public static final String A00(ThreadSummary threadSummary) {
        String strValueOf = String.valueOf(threadSummary != null ? Long.valueOf(threadSummary.A06) : null);
        if (C1289065j.A02(strValueOf)) {
            return null;
        }
        return strValueOf;
    }
}
