package com.facebook.messaging.graph.plugins.sharecontact.entrypoints.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import p000X.C273418w;
import p000X.C35533Gtw;
import p000X.EnumC34131dQ;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GL2;
import p000X.GS9;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public final class ThreadSettingsShareContactRow {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public User A03;

    public final C35533Gtw A00() {
        GS9 gs9A00 = GS9.A00();
        GS9.A01(this.A00, gs9A00, 2132032980);
        GS9 gs9A04 = gs9A00.A04(FND.A2R);
        gs9A04.A00 = 2133797548L;
        GS9.A02(EnumC34141dR.A3C, null, gs9A04);
        gs9A04.A05 = new GL2(null, null, EnumC34131dQ.A6l, null, null);
        return C35533Gtw.A00(ViewOnClickListenerC48818NbV.A00(this, 79), gs9A04);
    }
}
