package com.facebook.messaging.communitymessaging.plugins.helperbot.listitem;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC22363AkO;
import p000X.AbstractC474926y;
import p000X.C0X0;
import p000X.C197419Rp;
import p000X.C1GB;
import p000X.C24593BiI;
import p000X.C24750yX;
import p000X.C41681s6;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22329Ajq;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class HelperBotResponsesListItem {
    public static final C1GB A00(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE, InterfaceC22329Ajq interfaceC22329Ajq) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A0u(3, c0x0, threadKey, interfaceC165037nE, fbUserSession);
        if (interfaceC22329Ajq instanceof C197419Rp) {
            ImmutableList immutableList = ((C197419Rp) interfaceC22329Ajq).A00;
            if (!immutableList.isEmpty()) {
                C24593BiI c24593BiI = new C24593BiI();
                c24593BiI.A01 = fbUserSession;
                c24593BiI.A02 = interfaceC187048r6;
                c24593BiI.A03 = threadKey;
                c24593BiI.A05 = immutableList;
                c24593BiI.A04 = interfaceC165037nE;
                c24593BiI.A00 = c0x0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24593BiI;
            }
        }
        return AbstractC474926y.A00(c41681s6).A00;
    }
}
