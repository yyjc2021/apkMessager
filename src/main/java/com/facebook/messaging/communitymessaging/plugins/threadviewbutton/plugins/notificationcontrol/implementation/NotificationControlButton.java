package com.facebook.messaging.communitymessaging.plugins.threadviewbutton.plugins.notificationcontrol.implementation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import p000X.C0X0;
import p000X.C134296Sd;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C60U;
import p000X.InterfaceC141096ir;

/* loaded from: classes5.dex */
public final class NotificationControlButton {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final ThreadKey A08;
    public final C60U A09;
    public final InterfaceC141096ir A0A;
    public final ThreadViewColorScheme A0B;
    public final C134296Sd A0C;

    public NotificationControlButton(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C60U c60u, InterfaceC141096ir interfaceC141096ir, ThreadViewColorScheme threadViewColorScheme, C134296Sd c134296Sd) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadViewColorScheme, 3);
        C24750yX.A0G(threadKey, 4);
        C24750yX.A0G(c0x0, 5);
        C24750yX.A0G(c134296Sd, 6);
        C24750yX.A0G(interfaceC141096ir, 7);
        this.A00 = context;
        this.A09 = c60u;
        this.A0B = threadViewColorScheme;
        this.A08 = threadKey;
        this.A01 = c0x0;
        this.A0C = c134296Sd;
        this.A0A = interfaceC141096ir;
        this.A02 = fbUserSession;
        this.A07 = C273318u.A00(68314);
        this.A06 = C273318u.A01(context, 66318);
        this.A05 = C273518x.A00(16710);
        this.A03 = C273318u.A00(83048);
        this.A04 = C273318u.A00(82967);
    }
}
