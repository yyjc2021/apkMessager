package com.facebook.messaging.moretab.plugins.core.tabcontent;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C33931d2;
import p000X.InterfaceC883249o;

/* loaded from: classes2.dex */
public final class MoreTabContentImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C33931d2 A03;
    public final InterfaceC883249o A04;
    public final MigColorScheme A05;

    public MoreTabContentImplementation(Context context, FbUserSession fbUserSession, C33931d2 c33931d2, InterfaceC883249o interfaceC883249o, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(interfaceC883249o, 4);
        C24750yX.A0G(c33931d2, 5);
        this.A05 = migColorScheme;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = interfaceC883249o;
        this.A03 = c33931d2;
        this.A02 = C273518x.A00(16710);
    }
}
