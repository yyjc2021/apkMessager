package com.facebook.messaging.reactions.plugins.reactions.messagenux.decoration;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableCollection;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C178368a2;
import p000X.C179028bG;
import p000X.C179438c3;
import p000X.C181488gO;
import p000X.C1C7;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C41681s6;
import p000X.C4GG;
import p000X.C8Uz;
import p000X.InterfaceC141096ir;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22171Agz;

/* loaded from: classes5.dex */
public abstract class MessageNuxDecoration {
    public static final C26T A00(C0X0 c0x0, FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C178368a2 c178368a2, C181488gO c181488gO) {
        FbUserSession fbUserSession2;
        C1GB c1gbALE;
        InterfaceC22171Agz interfaceC22171Agz;
        C24750yX.A0G(c1gb, 1);
        C24750yX.A0G(c181488gO, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(c0x0, 4);
        C24750yX.A0G(c178368a2, 5);
        C24750yX.A0G(fbUserSession, 7);
        C179028bG c179028bG = (C179028bG) C1C7.A02(null, fbUserSession, 67001);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gb);
        boolean z = c178368a2.A03;
        C4GG it = ((ImmutableCollection) ((C8Uz) c179028bG.A08.A00.get()).A00.values()).iterator();
        C24750yX.A0C(it);
        while (true) {
            if (it.hasNext()) {
                interfaceC22171Agz = (InterfaceC22171Agz) it.next();
                fbUserSession2 = c179028bG.A00;
                if (interfaceC22171Agz.D8m(fbUserSession2, c181488gO)) {
                    break;
                }
            } else {
                C0M4 c0m4 = c179028bG.A0B.A00;
                C179438c3 c179438c3 = (C179438c3) c0m4.get();
                fbUserSession2 = c179028bG.A00;
                if (!c179438c3.A00(fbUserSession2, c181488gO, z) || (interfaceC22171Agz = (C179438c3) c0m4.get()) == null) {
                    c1gbALE = null;
                }
            }
        }
        c1gbALE = interfaceC22171Agz.ALE(c0x0, fbUserSession2, c41681s6, interfaceC187048r6, interfaceC141096ir, c181488gO);
        c26uA01.A2P(c1gbALE);
        return c26uA01.A00;
    }
}
