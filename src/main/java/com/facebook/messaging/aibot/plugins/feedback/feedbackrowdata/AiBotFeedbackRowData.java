package com.facebook.messaging.aibot.plugins.feedback.feedbackrowdata;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import p000X.C181298g4;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class AiBotFeedbackRowData {
    public final FbUserSession A00;
    public final Message A01;
    public final C181298g4 A02;

    public AiBotFeedbackRowData(FbUserSession fbUserSession, Message message, C181298g4 c181298g4) {
        C24750yX.A0G(message, 1);
        C24750yX.A0G(c181298g4, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = message;
        this.A02 = c181298g4;
        this.A00 = fbUserSession;
    }
}
