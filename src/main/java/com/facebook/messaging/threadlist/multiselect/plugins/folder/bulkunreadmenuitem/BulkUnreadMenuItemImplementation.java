package com.facebook.messaging.threadlist.multiselect.plugins.folder.bulkunreadmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;

/* loaded from: classes7.dex */
public final class BulkUnreadMenuItemImplementation {
    public final Context A00;
    public final FbUserSession A01;

    public BulkUnreadMenuItemImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
    }
}
