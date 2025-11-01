package com.facebook.messaging.msys.lifecycle.plugins.lifecycle.userprefs;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C2Vc;

/* loaded from: classes2.dex */
public final class UserPrefsMsysLifecyclePluginImplementation {
    public final C2Vc A00;
    public final Context A01;
    public final FbUserSession A02;

    public UserPrefsMsysLifecyclePluginImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = (C2Vc) C1C7.A01(null, null, fbUserSession, 65616);
    }
}
