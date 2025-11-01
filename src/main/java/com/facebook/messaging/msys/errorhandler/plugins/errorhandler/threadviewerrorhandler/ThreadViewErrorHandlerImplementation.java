package com.facebook.messaging.msys.errorhandler.plugins.errorhandler.threadviewerrorhandler;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes4.dex */
public final class ThreadViewErrorHandlerImplementation {
    public final Context A00;
    public final LifecycleOwner A01;
    public final FbUserSession A02;
    public final C273418w A03;

    public ThreadViewErrorHandlerImplementation(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(lifecycleOwner, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A00 = context;
        this.A01 = lifecycleOwner;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A00(67379);
    }
}
