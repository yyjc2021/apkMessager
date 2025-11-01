package com.facebook.messaging.communitymessaging.plugins.channelinvite.threadviewtitlebarchannelinvitebutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C60U;

/* loaded from: classes4.dex */
public final class ThreadViewTitleBarChannelInviteButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C60U A02;
    public final ThreadViewColorScheme A03;

    @NeverInline
    public ThreadViewTitleBarChannelInviteButtonImplementation(Context context, FbUserSession fbUserSession, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        C18P.A1I(context, threadViewColorScheme);
        C24750yX.A0G(fbUserSession, 4);
        this.A00 = context;
        this.A03 = threadViewColorScheme;
        this.A02 = c60u;
        this.A01 = fbUserSession;
    }
}
