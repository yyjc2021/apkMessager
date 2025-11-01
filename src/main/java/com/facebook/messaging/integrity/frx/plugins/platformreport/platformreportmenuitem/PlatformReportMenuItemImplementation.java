package com.facebook.messaging.integrity.frx.plugins.platformreport.platformreportmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C1072752b;
import p000X.C113325Ti;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C29931Lm;
import p000X.C34331dm;
import p000X.EnumC113315Th;
import p000X.EnumC113335Tj;
import p000X.HRJ;

/* loaded from: classes7.dex */
public abstract class PlatformReportMenuItemImplementation {
    public static final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, User user) {
        C18Q.A0J(0, threadSummary, c0x0, fbUserSession, context);
        C113325Ti c113325Ti = (C113325Ti) AbstractC272018e.A05(67969);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 65696);
        EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession, threadSummary, C0RG.A0N);
        if (enumC113335TjA00 == EnumC113335Tj.A04 || enumC113335TjA00 == EnumC113335Tj.A0L) {
            ((HRJ) c271918dA0J.get()).DA0(c0x0, fbUserSession, enumC113335TjA00, threadSummary, EnumC113315Th.A0S);
        } else {
            if (user == null || !user.A0D()) {
                return;
            }
            ((HRJ) c271918dA0J.get()).D9z(c0x0, fbUserSession, EnumC113335Tj.A12, threadSummary);
        }
    }

    public static final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        boolean zA0Q = C24750yX.A0Q(0, threadSummary, fbUserSession);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 49244);
        C271918d c271918dA00 = C271918d.A00(67131);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!ThreadKey.A0s(threadKeyA0b) && !ThreadKey.A0u(threadKeyA0b) && threadSummary.A2W) {
            C34331dm c34331dm = (C34331dm) C272118f.A01(67365);
            C1072752b c1072752b = (C1072752b) c29931LmA0L.get();
            c271918dA00.get();
            if (c34331dm.A03(fbUserSession, 54) && !threadKeyA0b.A1X()) {
                User userA02 = c1072752b.A02(threadKeyA0b);
                if (userA02 != null && userA02.A0D() == zA0Q) {
                    return zA0Q;
                }
                if ((ThreadKey.A0q(threadKeyA0b) || (threadKeyA0b.A1L() && threadSummary.A0l == null)) && C18N.A1X(C1CO.A08(), 36312084472205740L)) {
                    return zA0Q;
                }
            }
        }
        return false;
    }
}
