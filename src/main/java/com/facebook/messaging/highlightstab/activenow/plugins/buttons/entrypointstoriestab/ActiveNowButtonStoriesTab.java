package com.facebook.messaging.highlightstab.activenow.plugins.buttons.entrypointstoriestab;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C18P;
import p000X.C33901cz;
import p000X.EKK;
import p000X.InterfaceC883249o;

/* loaded from: classes7.dex */
public final class ActiveNowButtonStoriesTab {
    public final EKK A00;
    public final Context A01;
    public final FbUserSession A02;
    public final InterfaceC883249o A03;
    public final MigColorScheme A04;
    public final C33901cz A05;

    public ActiveNowButtonStoriesTab(Context context, FbUserSession fbUserSession, InterfaceC883249o interfaceC883249o, MigColorScheme migColorScheme, C33901cz c33901cz) {
        C18P.A1I(context, migColorScheme);
        this.A01 = context;
        this.A04 = migColorScheme;
        this.A02 = fbUserSession;
        this.A03 = interfaceC883249o;
        this.A05 = c33901cz;
        this.A00 = new EKK(context, fbUserSession, interfaceC883249o, migColorScheme, c33901cz);
    }
}
