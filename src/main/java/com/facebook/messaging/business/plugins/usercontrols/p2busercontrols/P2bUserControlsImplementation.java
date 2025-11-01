package com.facebook.messaging.business.plugins.usercontrols.p2busercontrols;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93754aD;
import p000X.C0X0;
import p000X.C18Q;

/* loaded from: classes5.dex */
public final class P2bUserControlsImplementation {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final AdminMessageCta A03;
    public final ThreadKey A04;
    public final String A05;

    public P2bUserControlsImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession, AdminMessageCta adminMessageCta, ThreadKey threadKey, String str) {
        C18Q.A0W(context, fbUserSession, adminMessageCta);
        AbstractC93754aD.A1M(threadKey, c0x0);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A03 = adminMessageCta;
        this.A05 = str;
        this.A04 = threadKey;
        this.A01 = c0x0;
    }
}
