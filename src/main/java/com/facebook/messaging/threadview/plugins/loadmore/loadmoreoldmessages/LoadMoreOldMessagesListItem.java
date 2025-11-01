package com.facebook.messaging.threadview.plugins.loadmore.loadmoreoldmessages;

import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.HPX;

/* loaded from: classes5.dex */
public final class LoadMoreOldMessagesListItem {
    public final FbUserSession A00;
    public final HPX A01;

    public LoadMoreOldMessagesListItem(FbUserSession fbUserSession, HPX hpx) {
        C18P.A1I(hpx, fbUserSession);
        this.A01 = hpx;
        this.A00 = fbUserSession;
    }
}
