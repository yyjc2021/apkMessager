package com.facebook.messaging.send.plugins.quickpromotion.threadviewtrigger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C4EB;

/* loaded from: classes9.dex */
public final class MessageSentQpTrigger {
    public C4EB A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public MessageSentQpTrigger(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A01 = C27791Ba.A00(context, 65619);
    }
}
