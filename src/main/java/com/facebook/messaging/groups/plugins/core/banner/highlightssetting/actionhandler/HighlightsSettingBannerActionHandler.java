package com.facebook.messaging.groups.plugins.core.banner.highlightssetting.actionhandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC29061Hl;
import p000X.C140226hG;
import p000X.C27489Cvy;
import p000X.C62082rd;
import p000X.InterfaceC164637mW;

/* loaded from: classes9.dex */
public final class HighlightsSettingBannerActionHandler {
    public FbUserSession A00;
    public C62082rd A01;
    public ThreadKey A02;
    public InterfaceC164637mW A03;

    public final void A00() {
        FbUserSession fbUserSession = this.A00;
        C140226hG c140226hG = (C140226hG) AbstractC29061Hl.A06(fbUserSession, 69307);
        C27489Cvy c27489Cvy = (C27489Cvy) AbstractC29061Hl.A06(fbUserSession, 69493);
        ThreadKey threadKey = this.A02;
        long j = threadKey.A04;
        c140226hG.A03(j);
        c140226hG.A02(j);
        this.A03.BdU(this.A01, threadKey, null, 1009, true);
        c27489Cvy.A00(threadKey);
    }
}
