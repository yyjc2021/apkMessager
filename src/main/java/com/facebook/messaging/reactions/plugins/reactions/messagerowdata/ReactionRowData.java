package com.facebook.messaging.reactions.plugins.reactions.messagerowdata;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.AbstractC272018e;
import p000X.C181248fy;
import p000X.C24750yX;
import p000X.C8Ya;

/* loaded from: classes5.dex */
public final class ReactionRowData {
    public final FbUserSession A00;
    public final Message A01;
    public final C8Ya A02;
    public final C181248fy A03;

    public ReactionRowData(FbUserSession fbUserSession, Message message, C181248fy c181248fy) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(message, 2);
        C24750yX.A0G(c181248fy, 3);
        this.A00 = fbUserSession;
        this.A01 = message;
        this.A03 = c181248fy;
        this.A02 = (C8Ya) AbstractC272018e.A05(68088);
    }
}
