package com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.messagefooterdecoration;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AnonymousClass001;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C195029Hz;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26T;
import p000X.C26u;
import p000X.C272118f;
import p000X.C41681s6;
import p000X.C4GG;
import p000X.C51682Qq;
import p000X.C9HH;
import p000X.C9KO;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class ChatEntityUserControlMessageFooterDecoration {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    public static final C9HH A00(C181488gO c181488gO) {
        C195029Hz c195029Hz = (C195029Hz) c181488gO.A04.A00(C195029Hz.class);
        if (c195029Hz != null) {
            C4GG c4ggA0e = C18N.A0e(c195029Hz.A00);
            while (c4ggA0e.hasNext()) {
                C9HH c9hh = (C9HH) C18N.A0o(c4ggA0e);
                if (c9hh.A01 == 1) {
                    return c9hh;
                }
            }
        }
        return null;
    }

    public static final boolean A01(C181488gO c181488gO) {
        ThreadKey threadKey;
        C24750yX.A0G(c181488gO, 1);
        C272118f.A01(68133);
        ThreadSummary threadSummary = c181488gO.A05;
        return C51682Qq.A00((threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : String.valueOf(threadKey.A0w())) && c181488gO.A0e && A00(c181488gO) != null;
    }

    public final C26T A02(C1GB c1gb, C41681s6 c41681s6) {
        C24750yX.A0G(c1gb, 1);
        C9HH c9hhA00 = A00(this.A02);
        if (c9hhA00 == null) {
            throw AnonymousClass001.A0O();
        }
        C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        C24750yX.A0H(fbUserSession, 1, interfaceC187048r6);
        C9KO c9ko = new C9KO();
        c9ko.A00 = fbUserSession;
        c9ko.A01 = interfaceC187048r6;
        c9ko.A02 = c9hhA00;
        return AbstractC165617oR.A0G(c26uA0V, c9ko);
    }
}
