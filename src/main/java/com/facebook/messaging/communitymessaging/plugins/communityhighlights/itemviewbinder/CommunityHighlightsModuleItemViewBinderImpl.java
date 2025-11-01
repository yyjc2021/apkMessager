package com.facebook.messaging.communitymessaging.plugins.communityhighlights.itemviewbinder;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC93754aD;
import p000X.BR0;
import p000X.C0X0;
import p000X.C24588BiD;
import p000X.C24750yX;
import p000X.InterfaceC877646s;
import p000X.SIU;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CommunityHighlightsModuleItemViewBinderImpl {
    public C0X0 A00;
    public FbUserSession A01;

    public final C24588BiD A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        SIU siu = (SIU) interfaceC877646s;
        long j = siu.A00;
        String str = siu.A02;
        BR0 br0 = siu.A01;
        FbUserSession fbUserSession = this.A01;
        C0X0 c0x0 = this.A00;
        C24750yX.A0G(br0, 4);
        AbstractC93754aD.A1M(fbUserSession, c0x0);
        C24588BiD c24588BiD = new C24588BiD();
        c24588BiD.A04 = migColorScheme;
        c24588BiD.A00 = j;
        c24588BiD.A05 = str;
        c24588BiD.A03 = br0;
        c24588BiD.A02 = fbUserSession;
        c24588BiD.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24588BiD;
    }
}
