package com.facebook.messaging.tray.plugins.loader.presence;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36141hF;
import p000X.C36171hI;

/* loaded from: classes2.dex */
public final class TrayPresenceLoaderImpl {
    public C36171hI A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C36141hF A04;
    public final Context A05;

    public TrayPresenceLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A05 = context;
        new C271918d(67938).get();
        this.A04 = new C36141hF(fbUserSession, context);
        this.A01 = C273518x.A00(68262);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68268);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68243);
        C36171hI c36171hI = C36171hI.A03;
        C24750yX.A0C(c36171hI);
        this.A00 = c36171hI;
    }
}
