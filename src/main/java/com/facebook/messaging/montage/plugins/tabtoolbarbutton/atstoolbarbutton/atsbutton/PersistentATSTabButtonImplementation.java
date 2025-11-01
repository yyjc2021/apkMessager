package com.facebook.messaging.montage.plugins.tabtoolbarbutton.atstoolbarbutton.atsbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes7.dex */
public final class PersistentATSTabButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public PersistentATSTabButtonImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(83179);
    }
}
