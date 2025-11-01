package com.facebook.messaging.integrity.plugins.featurelimits.hintcard;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;

/* loaded from: classes5.dex */
public final class MessengerOnlyAccountsHintCardImplementation {
    public final Context A00;
    public final FbUserSession A01;

    public MessengerOnlyAccountsHintCardImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
    }
}
