package com.facebook.messaging.business.plugins.ctmadcontext.adminmessagecta;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165637oT;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C94T;

/* loaded from: classes5.dex */
public final class AdContextAdminMessageCta {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C94T A02;
    public final AdminMessageCta A03;
    public final ThreadKey A04;
    public final String A05;
    public final Context A06;

    public AdContextAdminMessageCta(Context context, FbUserSession fbUserSession, AdminMessageCta adminMessageCta, ThreadKey threadKey, String str) {
        AbstractC165637oT.A1P(context, adminMessageCta, threadKey);
        C24750yX.A0G(fbUserSession, 5);
        this.A06 = context;
        this.A03 = adminMessageCta;
        this.A05 = str;
        this.A04 = threadKey;
        this.A00 = fbUserSession;
        this.A02 = new C94T(context);
        this.A01 = C273518x.A00(67355);
    }
}
