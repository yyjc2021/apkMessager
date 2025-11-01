package com.facebook.messaging.wellbeing.selfremediation.ignore.plugins.core.ignoremenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quicklog.reliability.UserFlowLogger;
import p000X.AbstractC93764aE;
import p000X.C0A8;
import p000X.C0X0;
import p000X.C1072752b;
import p000X.C18O;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C34420GQm;
import p000X.ECJ;
import p000X.EnumC34131dQ;
import p000X.FNA;
import p000X.GSZ;

/* loaded from: classes7.dex */
public final class IgnoreMessagesMenuItemImplementation {
    public FbUserSession A00;
    public C273418w A01;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C34420GQm A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        String strA01;
        AbstractC93764aE.A13(threadSummary, fbUserSession, context);
        C1072752b c1072752b = (C1072752b) C1C7.A05(fbUserSession, 49244);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey != null) {
            strA01 = c1072752b.A02.A01(c1072752b.A02(threadKey));
            if (strA01 == null) {
                strA01 = "";
            }
        }
        GSZ gsz = new GSZ();
        gsz.A00 = 20;
        gsz.A05(EnumC34131dQ.A51);
        GSZ.A02(context, gsz, ECJ.A1K() ? 2132035559 : 2132034100);
        gsz.A07(C18O.A0f(context, strA01, 2132034112));
        return C34420GQm.A00(gsz, "ignore messages");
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
