package com.facebook.messaging.communitymessaging.threadedreplies.plugins.titlebarbutton.subthreadlistbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.C134296Sd;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C60U;
import p000X.InterfaceC141096ir;

/* loaded from: classes5.dex */
public final class SubThreadListButton {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C60U A03;
    public final InterfaceC141096ir A04;
    public final ThreadViewColorScheme A05;
    public final C134296Sd A06;

    public SubThreadListButton(Context context, FbUserSession fbUserSession, C60U c60u, InterfaceC141096ir interfaceC141096ir, ThreadViewColorScheme threadViewColorScheme, C134296Sd c134296Sd) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c60u, 3);
        C24750yX.A0G(threadViewColorScheme, 4);
        C24750yX.A0G(c134296Sd, 5);
        C24750yX.A0G(interfaceC141096ir, 6);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = c60u;
        this.A05 = threadViewColorScheme;
        this.A06 = c134296Sd;
        this.A04 = interfaceC141096ir;
        this.A02 = C273318u.A00(82967);
    }
}
