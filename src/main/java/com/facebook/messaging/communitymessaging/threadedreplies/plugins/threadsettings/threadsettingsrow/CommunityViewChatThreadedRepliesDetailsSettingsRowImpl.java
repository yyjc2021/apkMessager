package com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30127E9n;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class CommunityViewChatThreadedRepliesDetailsSettingsRowImpl {
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;
    public InterfaceC30127E9n A03;

    public final C35533Gtw A00() {
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, 2132035265);
        gs9A00.A02 = FND.A0h;
        gs9A00.A00 = -298154130L;
        gs9A00.A01 = ViewOnClickListenerC34510Gai.A00(this, 36);
        GS9.A02(EnumC34141dR.A3a, null, gs9A00);
        gs9A00.A05 = new GL2(null, null, EnumC34131dQ.A7a, null, null);
        return new C35533Gtw(gs9A00);
    }
}
