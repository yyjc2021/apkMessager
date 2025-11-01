package com.facebook.messaging.threadview.plugins.unreaditem.unreaddivider;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C0X0;
import p000X.C24750yX;

/* loaded from: classes5.dex */
public final class UnreadDividerMessageListItem {
    public final C0X0 A00;
    public final FbUserSession A01;
    public final ThreadSummary A02;

    public UnreadDividerMessageListItem(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c0x0, 3);
        this.A01 = fbUserSession;
        this.A02 = threadSummary;
        this.A00 = c0x0;
    }
}
