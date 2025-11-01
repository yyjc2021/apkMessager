package com.facebook.messaging.fbtab.plugins.core.tabcontent;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34631eO;

/* loaded from: classes2.dex */
public final class FbTabContentImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C34631eO A02;
    public final C273418w A03;
    public final C273418w A04;
    public final MigColorScheme A05;

    public FbTabContentImplementation(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A00 = context;
        this.A05 = migColorScheme;
        this.A01 = fbUserSession;
        this.A02 = new C34631eO(2000L);
        this.A03 = C273318u.A00(98361);
        this.A04 = C273518x.A00(16710);
    }
}
