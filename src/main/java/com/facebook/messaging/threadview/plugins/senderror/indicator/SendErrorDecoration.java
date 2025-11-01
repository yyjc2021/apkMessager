package com.facebook.messaging.threadview.plugins.senderror.indicator;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentsSystrace;
import p000X.AbstractC165607oQ;
import p000X.C181488gO;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C26T;
import p000X.C26u;
import p000X.C41681s6;
import p000X.C9KT;
import p000X.InterfaceC187048r6;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public abstract class SendErrorDecoration {
    public static final C26T A00(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C18Q.A0J(1, c1gb, c181488gO, interfaceC187048r6, fbUserSession);
        try {
            ComponentsSystrace.A01("createSendErrorComponent");
            C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
            C9KT c9kt = new C9KT();
            c9kt.A00 = fbUserSession;
            c9kt.A02 = c181488gO;
            c9kt.A01 = interfaceC187048r6;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC165607oQ.A0X(c26uA0V, c9kt);
        } finally {
            ComponentsSystrace.A00();
        }
    }
}
