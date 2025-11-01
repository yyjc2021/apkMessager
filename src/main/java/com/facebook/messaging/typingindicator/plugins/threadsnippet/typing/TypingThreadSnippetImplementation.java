package com.facebook.messaging.typingindicator.plugins.threadsnippet.typing;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes3.dex */
public final class TypingThreadSnippetImplementation {
    public final C273418w A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public TypingThreadSnippetImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 69090);
    }
}
