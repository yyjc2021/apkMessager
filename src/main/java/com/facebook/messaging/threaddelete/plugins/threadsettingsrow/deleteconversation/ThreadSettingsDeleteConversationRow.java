package com.facebook.messaging.threaddelete.plugins.threadsettingsrow.deleteconversation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC44809L6o;
import p000X.C0RG;
import p000X.C113355Tl;
import p000X.C18N;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C2PF;
import p000X.C2TH;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.C4BJ;
import p000X.ECF;
import p000X.ECJ;
import p000X.EnumC34131dQ;

/* loaded from: classes7.dex */
public abstract class ThreadSettingsDeleteConversationRow {
    public static final C31788EtO A00(Context context, ThreadSummary threadSummary) {
        int i;
        C24750yX.A0G(context, 0);
        if (threadSummary == null) {
            throw C18N.A0j();
        }
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0Y(threadKey) || threadKey.A1L()) {
            i = 2132034136;
        } else if (C2TH.A07(threadSummary)) {
            i = 2132034135;
        } else {
            i = 2132034138;
            if (C2TH.A08(threadSummary)) {
                i = 2132034134;
            }
        }
        C2ZU c2zu = new C2ZU(EnumC34131dQ.A7h);
        String strA0t = C18N.A0t(context, i);
        String strA00 = AbstractC44809L6o.A00(114);
        return new C31788EtO(null, c2zu, ECF.A12(), C0RG.A00, strA00, strA0t, null, null, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0066, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A03(), 72341147778882131L) != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 1);
        C271918d c271918dA00 = C271918d.A00(100163);
        if (threadSummary != null && !ECJ.A1J()) {
            if (!ECJ.A1U(threadSummary)) {
                if (!((C113355Tl) c271918dA00.get()).A09(threadSummary)) {
                    c271918dA00.get();
                    C4BJ c4bj = (C4BJ) C272118f.A01(66262);
                    Object objA05 = C1C7.A05(fbUserSession, 98792);
                    User userAwz = c4bj.Awz();
                    if (userAwz != null && userAwz.A1G != null) {
                        synchronized (objA05) {
                        }
                    }
                    ThreadKey threadKey = threadSummary.A0i;
                    if (threadKey.A1C()) {
                        C272118f.A01(100108);
                        if (!C2PF.A00(fbUserSession, threadSummary)) {
                        }
                    }
                    if (threadKey.A1F() && C18N.A1X(C1CO.A03(), 72341147779340890L)) {
                        return true;
                    }
                    if ((threadKey.A1L() || threadKey.A1A()) && C18N.A1X(C1CO.A03(), 72341147779406427L)) {
                        return true;
                    }
                }
                return true;
            }
        }
        return false;
    }
}
