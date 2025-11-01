package com.facebook.messaging.threadlist.plugins.core.threadname.standard;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C51412Ph;
import p000X.C52342Tr;
import p000X.C61812rB;

/* loaded from: classes2.dex */
public final class StandardThreadNameImplementation {
    public final C0K4 A00;

    public StandardThreadNameImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = AnonymousClass016.A01(new C61812rB(fbUserSession, 32));
    }

    public final C52342Tr A00(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        String str = threadSummary.A1s;
        if (str == null) {
            str = "";
        }
        return str.length() > 0 ? new C52342Tr(str, C17700kr.A00) : new C52342Tr(null, ((C51412Ph) this.A00.getValue()).A00(threadSummary).A02);
    }
}
