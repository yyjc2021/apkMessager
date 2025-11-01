package com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.ignoregroupmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.C0A8;
import p000X.C0X0;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C34420GQm;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.FNA;
import p000X.GSZ;
import p000X.InterfaceC90164Io;

/* loaded from: classes7.dex */
public final class IgnoreGroupMenuItemImplementation {
    public FbUserSession A00;
    public C273418w A01;

    public final C34420GQm A00(Context context) {
        InterfaceC90164Io interfaceC90164IoA0A = C1CO.A0A(context);
        GSZ gsz = new GSZ();
        gsz.A00 = 22;
        gsz.A05(EnumC34131dQ.A51);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA0A;
        GSZ.A02(context, gsz, mobileConfigUnsafeContext.Ac4(36311251248286673L) ? 2132035559 : 2132034101);
        GSZ.A01(context, gsz, mobileConfigUnsafeContext.Ac4(36311251248286673L) ? 2132035558 : 2132034113);
        return C34420GQm.A00(gsz, "ignore group thread shortcut");
    }

    public final void A01(C0X0 c0x0, ThreadSummary threadSummary) {
        C18O.A1K(threadSummary, 0, c0x0);
        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
        long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(57147395);
        C18O.A1I(userFlowLogger, "inbox_thread_actions", jGenerateNewFlowId, false);
        C273418w.A0G(this.A01);
        FbUserSession fbUserSession = this.A00;
        FNA fna = FNA.A0I;
        if (C0A8.A01(c0x0)) {
            C24750yX.A0G(fbUserSession, 0);
            ECJ.A0s(c0x0, threadSummary, fna, jGenerateNewFlowId);
        }
    }
}
