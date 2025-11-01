package com.facebook.messaging.business.bizrtc.plugins.entrypoint.dataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class PageRtcEntrypointDataLoad {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;

    public PageRtcEntrypointDataLoad(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = fbUserSession;
        this.A01 = C273318u.A01(context, 99501);
        this.A02 = C273318u.A01(context, 69059);
    }
}
