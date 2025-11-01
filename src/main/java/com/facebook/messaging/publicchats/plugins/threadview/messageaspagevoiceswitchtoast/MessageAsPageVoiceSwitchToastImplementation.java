package com.facebook.messaging.publicchats.plugins.threadview.messageaspagevoiceswitchtoast;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EAJ;
import p000X.InterfaceC1519378y;
import p000X.InterfaceC163717ku;

/* loaded from: classes4.dex */
public final class MessageAsPageVoiceSwitchToastImplementation {
    public View A00;
    public boolean A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final EAJ A07;
    public final InterfaceC163717ku A08;
    public final InterfaceC1519378y A09;

    public MessageAsPageVoiceSwitchToastImplementation(Context context, FbUserSession fbUserSession, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC1519378y interfaceC1519378y) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC1519378y, 2);
        C24750yX.A0G(eaj, 3);
        C24750yX.A0G(interfaceC163717ku, 4);
        this.A02 = context;
        this.A09 = interfaceC1519378y;
        this.A07 = eaj;
        this.A08 = interfaceC163717ku;
        this.A03 = fbUserSession;
        this.A05 = C273318u.A00(100163);
        this.A06 = C273318u.A00(66265);
        this.A04 = C273518x.A00(65663);
    }
}
