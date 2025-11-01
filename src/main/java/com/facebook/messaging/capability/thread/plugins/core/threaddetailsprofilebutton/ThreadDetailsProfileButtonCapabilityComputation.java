package com.facebook.messaging.capability.thread.plugins.core.threaddetailsprofilebutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC272018e;
import p000X.AbstractC34394GLv;
import p000X.C180958fI;
import p000X.C18Q;
import p000X.C1CR;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2MA;
import p000X.C2MO;
import p000X.C34441dx;
import p000X.C5UL;
import p000X.ECI;

/* loaded from: classes7.dex */
public final class ThreadDetailsProfileButtonCapabilityComputation {
    public final C273418w A00 = C273318u.A00(68277);

    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        C18Q.A0J(0, context, c34441dx, threadSummary, fbUserSession);
        if (!ECI.A0L().A03(fbUserSession, 48) || user == null || user.A0X == C1CR.A05) {
            return;
        }
        if (!user.A0D()) {
            if (user.A02() == C2MA.FULLY_BLOCKED) {
                return;
            }
            C273418w.A0G(this.A00);
            if (C5UL.A00(fbUserSession, user.A0n) || user.A05) {
                return;
            }
            if (((C180958fI) AbstractC272018e.A05(101073)).A03() || threadSummary.A0i.A12()) {
                if (AbstractC34394GLv.A02(user)) {
                    return;
                }
            } else if (threadSummary.Adv() == C2MO.A02) {
                return;
            }
        }
        c34441dx.A00(8);
    }
}
