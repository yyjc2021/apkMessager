package com.facebook.messaging.inbox.fragment.plugins.core.performancemanager;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C127485zZ;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.InterfaceC164137le;

/* loaded from: classes4.dex */
public final class PerformanceScrollListenerPluginImplementation {
    public final InterfaceC164137le A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public PerformanceScrollListenerPluginImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = fbUserSession;
        this.A01 = AbstractC29061Hl.A00(context, fbUserSession, 67964);
        this.A00 = ((C127485zZ) new C271918d(101013).get()).A00(context, fbUserSession, 5505081, "inbox_scroll_perf");
    }
}
