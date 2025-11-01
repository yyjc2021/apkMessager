package com.facebook.messaging.threadlist.plugins.messengerui.threadtimestamp;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C2VJ;

/* loaded from: classes2.dex */
public final class MessengerThreadListTimestamp {
    public final Context A00;
    public final FbUserSession A01;

    public MessengerThreadListTimestamp(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    public final String A00(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        C273418w c273418wA00 = C27791Ba.A00(this.A00, 68519);
        long j = threadSummary.A0N;
        if (j > 0) {
            return ((C2VJ) c273418wA00.A00.get()).A03(j);
        }
        return null;
    }
}
