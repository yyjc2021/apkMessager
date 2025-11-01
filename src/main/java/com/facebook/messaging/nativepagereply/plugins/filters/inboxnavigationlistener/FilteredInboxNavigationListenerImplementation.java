package com.facebook.messaging.nativepagereply.plugins.filters.inboxnavigationlistener;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;

/* loaded from: classes2.dex */
public final class FilteredInboxNavigationListenerImplementation {
    public final FbUserSession A00;
    public final Context A01;

    public FilteredInboxNavigationListenerImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A00 = fbUserSession;
    }
}
