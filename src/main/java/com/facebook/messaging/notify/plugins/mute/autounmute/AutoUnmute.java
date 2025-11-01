package com.facebook.messaging.notify.plugins.mute.autounmute;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class AutoUnmute {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public AutoUnmute(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A00 = C273518x.A00(65663);
        this.A01 = C273318u.A01(context, 16689);
    }
}
