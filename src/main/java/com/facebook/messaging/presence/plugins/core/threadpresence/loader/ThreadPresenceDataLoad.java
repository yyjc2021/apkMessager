package com.facebook.messaging.presence.plugins.core.threadpresence.loader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93764aE;
import p000X.C180548eO;
import p000X.C206949rk;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class ThreadPresenceDataLoad {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final C206949rk A03;
    public final Context A04;

    public ThreadPresenceDataLoad(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        AbstractC93764aE.A0k(1, context, c180548eO, fbUserSession);
        this.A04 = context;
        this.A02 = threadKey;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(67402);
        this.A03 = new C206949rk(this, c180548eO);
    }
}
