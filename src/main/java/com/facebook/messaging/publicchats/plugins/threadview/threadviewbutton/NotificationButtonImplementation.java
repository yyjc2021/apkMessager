package com.facebook.messaging.publicchats.plugins.threadview.threadviewbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C60U;

/* loaded from: classes4.dex */
public final class NotificationButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final C60U A04;
    public final ThreadViewColorScheme A05;

    @NeverInline
    public NotificationButtonImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        C18Q.A0J(1, fbUserSession, threadViewColorScheme, context, threadKey);
        this.A01 = fbUserSession;
        this.A05 = threadViewColorScheme;
        this.A00 = context;
        this.A03 = threadKey;
        this.A04 = c60u;
        this.A02 = C273318u.A01(context, 16689);
    }
}
