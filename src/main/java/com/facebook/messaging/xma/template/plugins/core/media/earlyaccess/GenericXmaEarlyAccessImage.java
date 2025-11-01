package com.facebook.messaging.xma.template.plugins.core.media.earlyaccess;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.C119085j7;
import p000X.C138736ef;
import p000X.C24750yX;
import p000X.C9L3;
import p000X.InterfaceC22305AjS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class GenericXmaEarlyAccessImage {
    public FbUserSession A00;
    public InterfaceC22305AjS A01;
    public Float A02;

    public final C9L3 A00(MigColorScheme migColorScheme) {
        C119085j7 c119085j7A0y;
        InterfaceC22305AjS interfaceC22305AjS = this.A01;
        C138736ef c138736efAyI = interfaceC22305AjS.AyI();
        if (c138736efAyI == null || (c119085j7A0y = c138736efAyI.A0y()) == null || AbstractC165607oQ.A15(c119085j7A0y) == null) {
            return null;
        }
        FbUserSession fbUserSession = this.A00;
        Float f = this.A02;
        C24750yX.A0G(fbUserSession, 1);
        C9L3 c9l3 = new C9L3();
        c9l3.A00 = fbUserSession;
        c9l3.A01 = interfaceC22305AjS;
        c9l3.A02 = migColorScheme;
        c9l3.A03 = f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9l3;
    }
}
