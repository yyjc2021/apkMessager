package com.facebook.messaging.translation.plugins.messagerowdata;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.C181248fy;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class TranslationMessageRowData {
    public final FbUserSession A00;
    public final Message A01;
    public final C181248fy A02;

    public TranslationMessageRowData(FbUserSession fbUserSession, Message message, C181248fy c181248fy) {
        C24750yX.A0G(message, 1);
        C24750yX.A0G(c181248fy, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = message;
        this.A02 = c181248fy;
        this.A00 = fbUserSession;
    }
}
