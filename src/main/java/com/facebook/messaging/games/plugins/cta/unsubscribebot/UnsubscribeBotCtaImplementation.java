package com.facebook.messaging.games.plugins.cta.unsubscribebot;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C18Q;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class UnsubscribeBotCtaImplementation {
    public final FbUserSession A00;
    public final AdminMessageCta A01;
    public final ThreadKey A02;
    public final String A03;
    public final Context A04;

    public UnsubscribeBotCtaImplementation(Context context, FbUserSession fbUserSession, AdminMessageCta adminMessageCta, ThreadKey threadKey, String str) {
        C18Q.A0W(context, fbUserSession, adminMessageCta);
        C24750yX.A0G(threadKey, 5);
        this.A04 = context;
        this.A00 = fbUserSession;
        this.A01 = adminMessageCta;
        this.A03 = str;
        this.A02 = threadKey;
    }
}
