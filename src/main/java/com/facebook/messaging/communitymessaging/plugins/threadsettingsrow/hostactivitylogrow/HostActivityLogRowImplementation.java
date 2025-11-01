package com.facebook.messaging.communitymessaging.plugins.threadsettingsrow.hostactivitylogrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C0RG;
import p000X.C18O;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.C35533Gtw;
import p000X.G9K;

/* loaded from: classes7.dex */
public final class HostActivityLogRowImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadSummary A03;
    public C33901cz A04;

    public final C35533Gtw A00() {
        ThreadKey threadKey;
        G9K g9k = (G9K) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        C33901cz c33901cz = this.A04;
        Integer num = C0RG.A01;
        ThreadSummary threadSummary = this.A03;
        return g9k.A00(context, fbUserSession, c33901cz, num, (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : C18O.A0g(threadKey));
    }
}
