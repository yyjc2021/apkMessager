package com.facebook.messaging.business.plugins.igctm.threadviewlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C273418w;
import p000X.C27791Ba;

/* loaded from: classes5.dex */
public final class CtmOnIgThreadViewLifecycleImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final Context A02;

    public CtmOnIgThreadViewLifecycleImpl(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A02 = context;
        this.A00 = fbUserSession;
        this.A01 = C27791Ba.A00(context, 99535);
    }
}
