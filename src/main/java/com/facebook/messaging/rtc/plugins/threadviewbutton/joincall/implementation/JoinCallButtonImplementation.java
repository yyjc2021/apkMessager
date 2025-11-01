package com.facebook.messaging.rtc.plugins.threadviewbutton.joincall.implementation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.A20;
import p000X.AbstractC118605iD;
import p000X.AbstractC31971Xk;
import p000X.AbstractC40721qH;
import p000X.C18960nH;
import p000X.C273418w;
import p000X.C2PF;
import p000X.C34209GCn;
import p000X.C60U;
import p000X.C8BB;

/* loaded from: classes5.dex */
public final class JoinCallButtonImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;
    public NavigationTrigger A09;
    public C60U A0A;
    public ThreadViewColorScheme A0B;
    public String A0C;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(JoinCallButtonImplementation joinCallButtonImplementation, boolean z) {
        boolean z2;
        ThreadKey threadKey = joinCallButtonImplementation.A08;
        if (threadKey.A1L()) {
            ThreadSummary threadSummary = joinCallButtonImplementation.A0A.A03;
            if (threadSummary == null || threadSummary.A1B == null) {
                C18960nH.A0E("VideoCallingButtonImplementation", "Incomplete thread summary information, unable to start or join multiway call");
                return;
            }
            Context context = joinCallButtonImplementation.A00;
            if (!AbstractC31971Xk.A00(context)) {
                z2 = AbstractC40721qH.A00(context);
            }
            boolean zA01 = AbstractC118605iD.A01(threadSummary);
            C273418w.A0G(joinCallButtonImplementation.A04);
            C2PF c2pf = (C2PF) C273418w.A0D(joinCallButtonImplementation.A07);
            FbUserSession fbUserSession = joinCallButtonImplementation.A01;
            String strA00 = A20.A00(c2pf.A01(fbUserSession, threadSummary), z, z2, zA01);
            C34209GCn c34209GCn = (C34209GCn) C273418w.A0D(joinCallButtonImplementation.A06);
            NavigationTrigger navigationTrigger = joinCallButtonImplementation.A09;
            c34209GCn.A01(context, fbUserSession, threadKey, threadSummary, null, strA00, navigationTrigger != null ? navigationTrigger.toString() : null, z);
            C273418w.A0G(joinCallButtonImplementation.A02);
            C8BB.A00(fbUserSession, navigationTrigger, threadKey.A02, true, z);
        }
    }
}
