package com.facebook.messaging.customthreads.plugins.core.theme.threadthemeinfo;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class ThreadThemeInfoData {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final ThreadViewSurfaceOptions A04;

    public ThreadThemeInfoData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewSurfaceOptions threadViewSurfaceOptions) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(fbUserSession, 4);
        this.A00 = context;
        this.A03 = threadKey;
        this.A04 = threadViewSurfaceOptions;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(67373);
    }
}
