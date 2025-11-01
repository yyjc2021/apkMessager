package com.facebook.messaging.communitymessaging.plugins.insights.insightsdashboardentrypointviewbinder;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165617oR;
import p000X.C23919BQw;
import p000X.C24187Bbk;
import p000X.C24188Bbl;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C41681s6;
import p000X.C4N;
import p000X.EnumC45451zD;
import p000X.InterfaceC877646s;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class InsightsDashboardEntryPointViewBinderImplementation {
    public FbUserSession A00;
    public C41681s6 A01;

    public final C26T A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C4N c4n = (C4N) interfaceC877646s;
        C24188Bbl c24188Bbl = null;
        C26u c26uA00 = C26D.A00(this.A01);
        C23919BQw c23919BQw = c4n.A02;
        int i = c23919BQw.A01;
        C24187Bbk c24187Bbk = null;
        if (i > 0) {
            FbUserSession fbUserSession = this.A00;
            C24750yX.A0G(fbUserSession, 1);
            c24188Bbl = new C24188Bbl();
            c24188Bbl.A00 = fbUserSession;
            c24188Bbl.A02 = migColorScheme;
            c24188Bbl.A01 = c4n;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c26uA00.A2P(c24188Bbl);
        int i2 = c23919BQw.A00;
        if (i2 > 0) {
            FbUserSession fbUserSession2 = this.A00;
            C24750yX.A0G(fbUserSession2, 1);
            c24187Bbk = new C24187Bbk();
            c24187Bbk.A00 = fbUserSession2;
            c24187Bbk.A02 = migColorScheme;
            c24187Bbk.A01 = c4n;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c26uA00.A2P(c24187Bbk);
        if (i2 > 0 || i > 0) {
            AbstractC165617oR.A1C(c26uA00, EnumC45451zD.A03);
        }
        return c26uA00.A00;
    }
}
