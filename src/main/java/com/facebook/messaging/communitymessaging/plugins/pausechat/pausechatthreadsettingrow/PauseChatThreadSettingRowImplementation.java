package com.facebook.messaging.communitymessaging.plugins.pausechat.pausechatthreadsettingrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C0X0;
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
public final class PauseChatThreadSettingRowImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public ThreadSummary A04;
    public MigColorScheme A05;

    public final C35533Gtw A00() {
        Context context;
        int i;
        String string;
        ThreadKey threadKey;
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, C2TH.A04(this.A04) ? 2132030102 : 2132030120);
        gs9A00.A02 = FND.A0n;
        gs9A00.A00 = -1982124588L;
        ThreadSummary threadSummary = this.A04;
        if (C2TH.A04(threadSummary)) {
            string = null;
        } else {
            if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1L()) {
                context = this.A00;
                i = 2132030119;
            } else {
                context = this.A00;
                i = 2132030134;
            }
            string = context.getString(i);
        }
        gs9A00.A0D = string;
        gs9A00.A01 = ViewOnClickListenerC34510Gai.A00(this, 32);
        GS9.A02(EnumC34141dR.A0r, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A1l, null, null);
        return new C35533Gtw(gs9A00);
    }
}
