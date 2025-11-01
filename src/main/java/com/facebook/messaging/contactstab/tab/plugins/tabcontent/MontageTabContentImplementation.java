package com.facebook.messaging.contactstab.tab.plugins.tabcontent;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C1eG;
import p000X.C1eH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class MontageTabContentImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final MigColorScheme A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public MontageTabContentImplementation(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A03 = migColorScheme;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(16710);
        this.A05 = AnonymousClass016.A01(C1eG.A00);
        this.A04 = AnonymousClass016.A01(C1eH.A00);
    }
}
