package com.facebook.messaging.inbox.tab.plugins.core.tabcontent;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28291Dn;
import p000X.InterfaceC883249o;

/* loaded from: classes2.dex */
public final class InboxTabContentImplementation {
    public final int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C28291Dn A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final InterfaceC883249o A09;
    public final MigColorScheme A0A;
    public final boolean A0B;

    public InboxTabContentImplementation(Context context, FbUserSession fbUserSession, InterfaceC883249o interfaceC883249o, MigColorScheme migColorScheme, int i, boolean z) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(interfaceC883249o, 3);
        C24750yX.A0G(fbUserSession, 4);
        this.A0A = migColorScheme;
        this.A01 = context;
        this.A09 = interfaceC883249o;
        this.A02 = fbUserSession;
        this.A0B = z;
        this.A00 = i;
        this.A08 = C273518x.A00(16710);
        this.A06 = C273518x.A00(67982);
        this.A07 = C273318u.A00(67983);
        this.A04 = C273518x.A00(83029);
        this.A05 = C273318u.A00(67731);
        this.A03 = (C28291Dn) C272118f.A01(131200);
    }
}
