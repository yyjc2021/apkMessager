package com.facebook.messaging.communitymessaging.plugins.communitydeprecationnotice.communitydeprecationnoticeviewbinder;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93754aD;
import p000X.C209749yV;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C46139Lrt;
import p000X.C9HF;
import p000X.InterfaceC877646s;
import p000X.SIT;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class CommunityDeprecationNoticeItemViewBinderImplementation {
    public FbUserSession A00;
    public C273418w A01;

    public final C46139Lrt A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        FbUserSession fbUserSession = this.A00;
        SIT sit = (SIT) interfaceC877646s;
        long j = sit.A00;
        C9HF c9hf = sit.A01;
        C209749yV c209749yV = (C209749yV) C273418w.A0D(this.A01);
        String strA00 = AbstractC56223RyW.A00(55);
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93754aD.A1M(c9hf, c209749yV);
        C46139Lrt c46139Lrt = new C46139Lrt();
        c46139Lrt.A01 = fbUserSession;
        c46139Lrt.A04 = migColorScheme;
        c46139Lrt.A00 = j;
        c46139Lrt.A05 = strA00;
        c46139Lrt.A02 = c9hf;
        c46139Lrt.A03 = c209749yV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46139Lrt;
    }
}
