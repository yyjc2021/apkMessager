package com.facebook.messaging.neo.plugins.quickpromotion.threadviewtrigger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes9.dex */
public final class MessengerKidsThreadContextFetchQpTrigger {
    public ThreadSummary A00;
    public ListenableFuture A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public MessengerKidsThreadContextFetchQpTrigger(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A05 = context;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A01(context, 99511);
        this.A04 = C273518x.A00(16440);
    }
}
