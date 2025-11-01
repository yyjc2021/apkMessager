package com.facebook.messaging.aibot.aistudiotab.plugins.tab.tabcontent;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC883249o;

/* loaded from: classes2.dex */
public final class AiStudioTabContentImplementation {
    public Fragment A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC883249o A07;
    public final MigColorScheme A08;

    public AiStudioTabContentImplementation(Context context, FbUserSession fbUserSession, InterfaceC883249o interfaceC883249o, MigColorScheme migColorScheme) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(interfaceC883249o, 3);
        C24750yX.A0G(fbUserSession, 4);
        this.A01 = context;
        this.A08 = migColorScheme;
        this.A07 = interfaceC883249o;
        this.A02 = fbUserSession;
        this.A05 = C273518x.A00(16710);
        this.A04 = C273518x.A00(66034);
        this.A03 = C273518x.A00(67762);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 82613);
    }
}
