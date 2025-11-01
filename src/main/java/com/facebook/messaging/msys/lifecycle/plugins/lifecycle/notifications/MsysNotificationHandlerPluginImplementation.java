package com.facebook.messaging.msys.lifecycle.plugins.lifecycle.notifications;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C23K;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC76223ei;

/* loaded from: classes2.dex */
public final class MsysNotificationHandlerPluginImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;

    public MsysNotificationHandlerPluginImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A07 = context;
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66241);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68035);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A04 = C273518x.A00(101364);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67932);
        this.A06 = C273518x.A00(68423);
    }

    public static final void A00(MsysNotificationHandlerPluginImplementation msysNotificationHandlerPluginImplementation, InterfaceC76223ei interfaceC76223ei) {
        ((C23K) msysNotificationHandlerPluginImplementation.A02.A00.get()).A00(interfaceC76223ei);
    }

    public static final void A01(MsysNotificationHandlerPluginImplementation msysNotificationHandlerPluginImplementation, InterfaceC76223ei interfaceC76223ei) {
        ((C23K) C273418w.A0D(msysNotificationHandlerPluginImplementation.A02)).A01(interfaceC76223ei);
    }
}
