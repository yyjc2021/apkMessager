package com.facebook.messaging.capability.thread.plugins.core.payments;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.C180148dZ;
import p000X.C182648ig;
import p000X.C18P;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C34441dx;
import p000X.C5S5;

/* loaded from: classes4.dex */
public abstract class PaymentCapabilityComputation {
    public static final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        C24750yX.A0G(context, 0);
        C18P.A1I(threadSummary, c34441dx);
        C24750yX.A0G(fbUserSession, 4);
        C180148dZ c180148dZ = (C180148dZ) C1C7.A05(fbUserSession, 66586);
        C271918d c271918dA00 = C271918d.A00(67775);
        if (!c180148dZ.A01(threadSummary.A0i, threadSummary, user) || user == null || ((C182648ig) c271918dA00.get()).A02(threadSummary, user) || user.A05 || C5S5.A00.A01(threadSummary, user)) {
            return;
        }
        c34441dx.A00(0);
    }
}
