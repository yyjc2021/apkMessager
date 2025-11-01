package com.facebook.messaging.msys.lifecycle.plugins.lifecycle.encryptedbackups;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes2.dex */
public final class EncryptedBackupsTraceConfigPluginImplementation {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    public EncryptedBackupsTraceConfigPluginImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = C273318u.A00(65963);
    }
}
