package com.facebook.messaging.periodicdeprecation.plugins.inboxlifecycle.periodicdeprecation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes2.dex */
public final class PeriodicDeprecationImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;

    @NeverInline
    public PeriodicDeprecationImplementation(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A01(context, 67057);
    }
}
