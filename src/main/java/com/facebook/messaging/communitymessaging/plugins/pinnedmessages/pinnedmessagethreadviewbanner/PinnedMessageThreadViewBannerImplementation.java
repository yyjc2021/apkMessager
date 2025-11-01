package com.facebook.messaging.communitymessaging.plugins.pinnedmessages.pinnedmessagethreadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C18P;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.InterfaceC165037nE;

/* loaded from: classes9.dex */
public final class PinnedMessageThreadViewBannerImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final InterfaceC165037nE A03;
    public final Context A04;

    public PinnedMessageThreadViewBannerImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        C18P.A1J(context, interfaceC165037nE);
        this.A04 = context;
        this.A02 = threadKey;
        this.A03 = interfaceC165037nE;
        this.A00 = fbUserSession;
        this.A01 = C27791Ba.A00(context, 131557);
    }
}
