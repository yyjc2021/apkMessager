package com.facebook.messaging.threadview.plugins.collapsingadminmessages.expandablerow;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C1927196v;
import p000X.C24750yX;
import p000X.C31925Evr;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC21998Adv;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ExpandableAdminMessageListItem {
    public static final C31925Evr A00(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC21998Adv interfaceC21998Adv, InterfaceC22329Ajq interfaceC22329Ajq, Capabilities capabilities) {
        C24750yX.A0I(interfaceC21998Adv, capabilities);
        C24750yX.A0G(fbUserSession, 5);
        C1927196v c1927196v = (C1927196v) interfaceC22329Ajq;
        C24750yX.A0G(c1927196v, 2);
        C31925Evr c31925Evr = new C31925Evr();
        c31925Evr.A00 = fbUserSession;
        c31925Evr.A03 = c1927196v;
        c31925Evr.A04 = capabilities;
        c31925Evr.A01 = interfaceC187048r6;
        c31925Evr.A02 = interfaceC21998Adv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31925Evr;
    }
}
