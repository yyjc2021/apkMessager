package com.facebook.messaging.inbox.jewel.jeweltab.plugins.core.tabcontent;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33931d2;

/* loaded from: classes2.dex */
public final class JewelTabContentImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C33931d2 A04;
    public final MigColorScheme A05;

    public JewelTabContentImplementation(Context context, FbUserSession fbUserSession, C33931d2 c33931d2, MigColorScheme migColorScheme) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(c33931d2, 4);
        this.A00 = context;
        this.A05 = migColorScheme;
        this.A01 = fbUserSession;
        this.A04 = c33931d2;
        this.A03 = C273518x.A00(16710);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 82326);
    }
}
