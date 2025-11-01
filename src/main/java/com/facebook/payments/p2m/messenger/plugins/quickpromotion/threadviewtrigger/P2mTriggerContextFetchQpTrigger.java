package com.facebook.payments.p2m.messenger.plugins.quickpromotion.threadviewtrigger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes9.dex */
public final class P2mTriggerContextFetchQpTrigger {
    public ListenableFuture A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public P2mTriggerContextFetchQpTrigger(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A05 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(99179);
        this.A03 = C273318u.A00(131660);
        this.A04 = C273518x.A00(16440);
    }
}
