package com.facebook.messaging.msys.lifecycle.plugins.lifecycle.pageadminnotifications;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C52532Vl;
import p000X.C62622sW;
import p000X.InterfaceC76223ei;

/* loaded from: classes2.dex */
public final class MsysPageAdminNotificationHandlerPluginImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC76223ei A02;
    public final C52532Vl A03;
    public final Context A04;

    public MsysPageAdminNotificationHandlerPluginImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A04 = context;
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A03 = (C52532Vl) AbstractC272018e.A08(context, null, 16797);
        this.A02 = new C62622sW(this, 9);
    }
}
