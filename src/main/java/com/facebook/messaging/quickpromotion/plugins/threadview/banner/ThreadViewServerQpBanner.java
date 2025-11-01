package com.facebook.messaging.quickpromotion.plugins.threadview.banner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.concurrent.Future;
import p000X.AbstractC22363AkO;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93734aB;
import p000X.C1Y5;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C44907LBm;
import p000X.C44912LBt;
import p000X.C44913LBv;
import p000X.ECF;
import p000X.LC1;
import p000X.OTw;

/* loaded from: classes9.dex */
public final class ThreadViewServerQpBanner {
    public InterstitialTriggerContext A00;
    public ThreadSummary A01;
    public LC1 A02;
    public Future A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final ThreadKey A0B;
    public final C44913LBv A0C;
    public final OTw A0D;
    public final AbstractC90674Kz A0E;

    public ThreadViewServerQpBanner(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        AbstractC22363AkO.A1U(context, threadKey, abstractC90674Kz, fbUserSession);
        this.A04 = context;
        this.A0B = threadKey;
        this.A0E = abstractC90674Kz;
        this.A05 = fbUserSession;
        this.A0A = C273318u.A00(68141);
        this.A09 = C273318u.A00(68140);
        this.A07 = C273318u.A01(context, 131310);
        this.A08 = ECF.A0Z();
        this.A06 = AbstractC93734aB.A0W();
        this.A0C = new C44913LBv((C44907LBm) C1Y5.A00("com_facebook_messaging_quickpromotion_plugins_interfaces_threadviewtrigger_ThreadViewQpTriggerInterfaceSpec", "All", new Object[]{context, threadKey, abstractC90674Kz, fbUserSession}));
        this.A0D = new C44912LBt(this);
    }
}
