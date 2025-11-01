package com.facebook.mediaplatform.lifecycle.plugins.messenger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class MessengerMediaPlatformLifecycleListener {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public MessengerMediaPlatformLifecycleListener(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = C273518x.A00(65573);
    }
}
