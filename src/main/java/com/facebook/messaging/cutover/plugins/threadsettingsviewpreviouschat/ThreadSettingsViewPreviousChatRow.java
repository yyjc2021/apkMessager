package com.facebook.messaging.cutover.plugins.threadsettingsviewpreviouschat;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import p000X.C18N;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class ThreadSettingsViewPreviousChatRow {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadKey A03;
    public final User A04;

    public ThreadSettingsViewPreviousChatRow(Context context, FbUserSession fbUserSession, ThreadKey threadKey, User user) {
        C18Q.A0W(fbUserSession, context, threadKey);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = threadKey;
        if (user == null) {
            throw C18N.A0j();
        }
        this.A04 = user;
        this.A02 = C273318u.A00(67786);
    }

    public final C35533Gtw A00() {
        EnumC34141dR enumC34141dR = EnumC34141dR.A0b;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1G;
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, 2132021876);
        GS9 gs9A04 = gs9A00.A04(FND.A2o);
        gs9A04.A00 = 1525331289L;
        GS9.A02(enumC34141dR, null, gs9A04);
        gs9A04.A05 = new GL2(null, null, enumC34131dQ, null, null);
        return C35533Gtw.A00(ViewOnClickListenerC48818NbV.A00(this, 77), gs9A04);
    }
}
