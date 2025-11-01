package com.facebook.presence.note.plugins.mention.spannable;

import android.text.Spannable;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C181488gO;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class NoteMentionSpannable {
    public final Spannable A00;
    public final FbUserSession A01;
    public final C181488gO A02;

    public NoteMentionSpannable(Spannable spannable, FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(spannable, 2);
        C24750yX.A0G(c181488gO, 3);
        this.A01 = fbUserSession;
        this.A00 = spannable;
        this.A02 = c181488gO;
    }
}
