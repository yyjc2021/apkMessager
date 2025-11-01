package com.facebook.rtc.plugins.calllifecycle.crossprofile;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class CrossProfileAutoConnectCallLifecycle {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;

    public CrossProfileAutoConnectCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = context;
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66124);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68170);
    }
}
