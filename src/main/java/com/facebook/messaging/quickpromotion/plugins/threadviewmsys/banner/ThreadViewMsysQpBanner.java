package com.facebook.messaging.quickpromotion.plugins.threadviewmsys.banner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC165607oQ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93764aE;
import p000X.C1Y5;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C44907LBm;
import p000X.C44913LBv;
import p000X.LC1;
import p000X.LCE;
import p000X.OTw;

/* loaded from: classes9.dex */
public final class ThreadViewMsysQpBanner {
    public InterstitialTriggerContext A00;
    public ThreadSummary A01;
    public LC1 A02;
    public ListenableFuture A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final ThreadKey A0C;
    public final C44913LBv A0D;
    public final OTw A0E;
    public final AbstractC90674Kz A0F;

    public ThreadViewMsysQpBanner(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey) {
        AbstractC93764aE.A0k(1, context, abstractC90674Kz, fbUserSession);
        this.A04 = context;
        this.A0C = threadKey;
        this.A0F = abstractC90674Kz;
        this.A05 = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 115545);
        this.A0A = C273318u.A00(68141);
        this.A07 = C273318u.A00(82953);
        this.A08 = C273518x.A00(68587);
        this.A09 = C273518x.A00(16433);
        this.A0B = AbstractC165607oQ.A0K();
        this.A0D = new C44913LBv((C44907LBm) C1Y5.A00("com_facebook_messaging_quickpromotion_plugins_interfaces_threadviewtrigger_ThreadViewQpTriggerInterfaceSpec", "All", new Object[]{context, threadKey, abstractC90674Kz, fbUserSession}));
        this.A0E = new LCE(this);
    }
}
