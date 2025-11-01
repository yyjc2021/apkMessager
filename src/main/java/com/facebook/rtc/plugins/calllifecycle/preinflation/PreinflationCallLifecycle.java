package com.facebook.rtc.plugins.calllifecycle.preinflation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class PreinflationCallLifecycle {
    public final Context A00;
    public final FbUserSession A01;

    public PreinflationCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
    }
}
