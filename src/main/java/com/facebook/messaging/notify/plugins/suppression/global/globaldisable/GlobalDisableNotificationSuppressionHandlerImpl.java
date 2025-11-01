package com.facebook.messaging.notify.plugins.suppression.global.globaldisable;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes3.dex */
public final class GlobalDisableNotificationSuppressionHandlerImpl {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final MessagingNotification A08;
    public final C1ZI A09;

    public GlobalDisableNotificationSuppressionHandlerImpl(Context context, FbUserSession fbUserSession, MessagingNotification messagingNotification, C1ZI c1zi) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(messagingNotification, 3);
        C24750yX.A0G(c1zi, 4);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A08 = messagingNotification;
        this.A09 = c1zi;
        this.A06 = C273518x.A00(66066);
        this.A03 = C273518x.A00(82986);
        this.A04 = C273318u.A00(82985);
        this.A05 = C273318u.A01(context, 16689);
        this.A07 = C273518x.A00(66068);
        this.A02 = C273518x.A00(101358);
    }
}
