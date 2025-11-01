package com.facebook.messaging.presence.plugins.msysreadpath.msyspresenceread;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes2.dex */
public final class MsysPresenceReadImplementation {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public MsysPresenceReadImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67932);
    }
}
