package com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.C0X0;
import p000X.C24721BkM;
import p000X.C27303CsI;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C4O;
import p000X.C52712Wn;
import p000X.InterfaceC875145m;
import p000X.InterfaceC877646s;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AdminSuggestedActionsViewBinderImplementation {
    public C0X0 A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C41681s6 A03;

    public final C24721BkM A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        FbUserSession fbUserSession = this.A01;
        C52712Wn c52712Wn = (C52712Wn) AbstractC29061Hl.A06(fbUserSession, 67855);
        C4O c4o = (C4O) interfaceC877646s;
        long j = c4o.A00;
        String str = c4o.A03;
        boolean zA00 = c52712Wn.A00(9, j);
        boolean zA002 = c52712Wn.A00(95, j);
        C273418w c273418wA0S = AbstractC22354AkF.A0S();
        InterfaceC875145m interfaceC875145m = this.A02;
        C27303CsI c27303CsI = new C27303CsI(c273418wA0S, this, str, j, zA00);
        C0X0 c0x0 = this.A00;
        AbstractC22361AkM.A0z(3, interfaceC875145m, c0x0, fbUserSession);
        C24721BkM c24721BkM = new C24721BkM();
        c24721BkM.A03 = c4o;
        c24721BkM.A05 = migColorScheme;
        c24721BkM.A02 = interfaceC875145m;
        c24721BkM.A07 = zA00;
        c24721BkM.A06 = zA002;
        c24721BkM.A04 = c27303CsI;
        c24721BkM.A00 = c0x0;
        c24721BkM.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24721BkM;
    }
}
