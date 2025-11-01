package com.facebook.messaging.capability.thread.plugins.core.rtcvoicecall;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2P5;
import p000X.C34441dx;
import p000X.C80183nt;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class RtcVoiceCallCapabilityComputation {
    public FbUserSession A00;
    public C273418w A01;

    public RtcVoiceCallCapabilityComputation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(66967);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ThreadSummary threadSummary, C34441dx c34441dx) {
        boolean z;
        C24750yX.A0J(threadSummary, c34441dx);
        if (ThreadKey.A0q(threadSummary.A0i)) {
            z = C2P5.A0G(threadSummary);
        }
        if (z) {
            c34441dx.A01(25);
            return;
        }
        if (C80183nt.A01(this.A00, threadSummary, (C80183nt) C273418w.A0D(this.A01), false)) {
            c34441dx.A00(25);
        }
    }
}
