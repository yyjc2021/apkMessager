package com.facebook.rtc.plugins.calllifecycle.logging;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class LoggingCallLifecycle {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;

    public LoggingCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A02 = C273518x.A00(66450);
    }
}
