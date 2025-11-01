package com.facebook.messaging.integrity.threadlimits.plugins.core.inboxlifecyclesuspense;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes4.dex */
public final class ThreadLimitsInboxLifecycleSuspenseListenerImplementation {
    public final LifecycleOwner A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final Context A03;

    public ThreadLimitsInboxLifecycleSuspenseListenerImplementation(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(lifecycleOwner, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A03 = context;
        this.A00 = lifecycleOwner;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(68574);
    }
}
