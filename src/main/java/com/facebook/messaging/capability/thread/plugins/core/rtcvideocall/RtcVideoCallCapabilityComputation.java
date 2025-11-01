package com.facebook.messaging.capability.thread.plugins.core.rtcvideocall;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C179818cm;
import p000X.C1C7;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2P5;
import p000X.C33901cz;
import p000X.C34441dx;
import p000X.C48332Ba;
import p000X.C80183nt;

/* loaded from: classes11.dex */
public final class RtcVideoCallCapabilityComputation {
    public final C273418w A00 = C273318u.A00(66967);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C34441dx c34441dx, C33901cz c33901cz) {
        boolean z;
        User userA00;
        AbstractC165637oT.A11(1, threadSummary, c34441dx, fbUserSession);
        ThreadKey threadKey = threadSummary.A0i;
        if (ThreadKey.A0q(threadKey)) {
            z = C2P5.A0G(threadSummary);
        }
        if (z) {
            c34441dx.A01(24);
            return;
        }
        C0M4 c0m4 = this.A00.A00;
        C80183nt c80183nt = (C80183nt) c0m4.get();
        boolean zA1C = threadKey.A1C();
        if (!zA1C || !C80183nt.A01(fbUserSession, threadSummary, c80183nt, true)) {
            C80183nt c80183nt2 = (C80183nt) c0m4.get();
            if (zA1C) {
                return;
            }
            boolean zA1U = AnonymousClass001.A1U(AbstractC272018e.A05(66156));
            if (c80183nt2.A02(fbUserSession, threadSummary, user, true, false, false) || !zA1U) {
                return;
            }
            UserKey userKeyA0R = ThreadKey.A0R(threadKey);
            if (userKeyA0R != null && (userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKeyA0R)) != null && userA00.A0D()) {
                if (c33901cz != null) {
                    c33901cz.A02(null, C179818cm.class);
                    return;
                }
                return;
            }
        }
        c34441dx.A00(24);
    }
}
