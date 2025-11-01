package com.facebook.messaging.tray.plugins.loader.closeconnections;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35961gv;

/* loaded from: classes2.dex */
public final class TrayCloseConnectionsLoaderImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C35961gv A04;
    public final AtomicBoolean A05;

    public TrayCloseConnectionsLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = fbUserSession;
        new C271918d(68244).get();
        this.A04 = new C35961gv(fbUserSession, context);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67406);
        this.A05 = new AtomicBoolean(false);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68243);
        this.A02 = C273518x.A00(67818);
    }
}
