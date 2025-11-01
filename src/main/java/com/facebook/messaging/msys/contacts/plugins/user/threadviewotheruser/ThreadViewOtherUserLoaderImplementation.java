package com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C9Ss;

/* loaded from: classes5.dex */
public final class ThreadViewOtherUserLoaderImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;
    public final C180548eO A07;
    public final C9Ss A08;
    public final AtomicBoolean A09;

    public ThreadViewOtherUserLoaderImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0W(context, fbUserSession, c180548eO);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = c180548eO;
        this.A06 = threadKey;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 16751);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A05 = C273318u.A01(context, 66826);
        this.A02 = AbstractC93734aB.A0W();
        this.A09 = AbstractC93744aC.A10();
        this.A08 = new C9Ss(this);
    }
}
