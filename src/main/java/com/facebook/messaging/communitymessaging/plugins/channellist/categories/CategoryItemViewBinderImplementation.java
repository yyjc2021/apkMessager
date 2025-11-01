package com.facebook.messaging.communitymessaging.plugins.channellist.categories;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165637oT;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18O;
import p000X.C24584Bi9;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C4P;
import p000X.InterfaceC877646s;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CategoryItemViewBinderImplementation {
    public C0X0 A00;
    public FbUserSession A01;
    public C41681s6 A02;

    public final C24584Bi9 A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C4P c4p = (C4P) interfaceC877646s;
        FbUserSession fbUserSession = this.A01;
        C0X0 c0x0 = this.A00;
        long j = c4p.A00;
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(AbstractC165637oT.A0V(C0RG.A00, true, 0), C0RG.A0u, true);
        C18O.A1M(fbUserSession, 1, c0x0);
        C24584Bi9 c24584Bi9 = new C24584Bi9();
        c24584Bi9.A02 = fbUserSession;
        c24584Bi9.A04 = c4p;
        c24584Bi9.A05 = migColorScheme;
        c24584Bi9.A01 = c0x0;
        c24584Bi9.A00 = j;
        c24584Bi9.A03 = c29xA0T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24584Bi9;
    }
}
