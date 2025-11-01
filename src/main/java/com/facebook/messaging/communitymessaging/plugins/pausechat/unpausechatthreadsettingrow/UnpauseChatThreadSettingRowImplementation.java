package com.facebook.messaging.communitymessaging.plugins.pausechat.unpausechatthreadsettingrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93764aE;
import p000X.C273418w;
import p000X.C2TH;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class UnpauseChatThreadSettingRowImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final ThreadSummary A03;
    public final MigColorScheme A04;

    public UnpauseChatThreadSettingRowImplementation(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        AbstractC93764aE.A0k(1, context, migColorScheme, fbUserSession);
        this.A00 = context;
        this.A03 = threadSummary;
        this.A04 = migColorScheme;
        this.A01 = fbUserSession;
        this.A02 = AbstractC22354AkF.A0O();
    }

    public final C35533Gtw A00() {
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, C2TH.A04(this.A03) ? 2132034900 : 2132031815);
        gs9A00.A02 = FND.A0p;
        gs9A00.A00 = -905585381L;
        gs9A00.A01 = ViewOnClickListenerC34510Gai.A00(this, 33);
        GS9.A02(EnumC34141dR.A0s, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A1n, null, null);
        return new C35533Gtw(gs9A00);
    }
}
