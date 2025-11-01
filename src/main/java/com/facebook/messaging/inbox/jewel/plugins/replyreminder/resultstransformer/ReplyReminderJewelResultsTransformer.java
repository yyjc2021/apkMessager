package com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer;

import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C81123pj;

/* loaded from: classes4.dex */
public final class ReplyReminderJewelResultsTransformer {
    public final C273418w A00;
    public final C81123pj A01;
    public final FbUserSession A02;

    public ReplyReminderJewelResultsTransformer(FbUserSession fbUserSession, C81123pj c81123pj) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c81123pj, 2);
        this.A02 = fbUserSession;
        this.A01 = c81123pj;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67968);
    }
}
