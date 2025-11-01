package com.facebook.messaging.connectivity.plugins.threadview.banner;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class ThreadViewConnectionStatusBanner {
    public final View.OnClickListener A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;

    public ThreadViewConnectionStatusBanner(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A04 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A01(context, 16731);
        this.A03 = C273518x.A00(49449);
        this.A00 = ViewOnClickListenerC48818NbV.A00(this, 73);
    }
}
