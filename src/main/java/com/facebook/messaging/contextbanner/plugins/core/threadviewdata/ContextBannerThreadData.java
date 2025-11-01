package com.facebook.messaging.contextbanner.plugins.core.threadviewdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C180548eO;
import p000X.C18Q;

/* loaded from: classes5.dex */
public final class ContextBannerThreadData {
    public ListenableFuture A00;
    public final Context A01;
    public final FbUserSession A02;
    public final ThreadKey A03;
    public final C180548eO A04;

    public ContextBannerThreadData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, fbUserSession, threadKey, c180548eO);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = threadKey;
        this.A04 = c180548eO;
    }
}
