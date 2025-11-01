package com.facebook.messaging.aibot.plugins.core.messagerowdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.C181248fy;
import p000X.C181298g4;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class AiBotNuxRowData {
    public final Context A00;
    public final FbUserSession A01;
    public final Message A02;
    public final C181248fy A03;
    public final C181298g4 A04;

    public AiBotNuxRowData(Context context, FbUserSession fbUserSession, Message message, C181248fy c181248fy, C181298g4 c181298g4) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(message, 2);
        C24750yX.A0G(c181248fy, 3);
        C24750yX.A0G(c181298g4, 4);
        C24750yX.A0G(fbUserSession, 5);
        this.A00 = context;
        this.A02 = message;
        this.A03 = c181248fy;
        this.A04 = c181298g4;
        this.A01 = fbUserSession;
    }
}
