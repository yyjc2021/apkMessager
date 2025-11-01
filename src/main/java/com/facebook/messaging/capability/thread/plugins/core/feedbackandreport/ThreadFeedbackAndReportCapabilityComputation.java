package com.facebook.messaging.capability.thread.plugins.core.feedbackandreport;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC113405Tq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC93724aA;
import p000X.C02P;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C32778FbZ;
import p000X.C34331dm;
import p000X.C34441dx;
import p000X.C5T5;
import p000X.ECJ;

/* loaded from: classes7.dex */
public final class ThreadFeedbackAndReportCapabilityComputation {
    public final C273418w A00;
    public final FbUserSession A01;

    public ThreadFeedbackAndReportCapabilityComputation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = fbUserSession;
        this.A00 = C273318u.A01(context, 100315);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ThreadSummary threadSummary, User user, C34441dx c34441dx) {
        ThreadKey threadKey;
        ThreadKey threadKey2;
        String str;
        C24750yX.A0J(threadSummary, c34441dx);
        C0M4 c0m4 = this.A00.A00;
        C32778FbZ c32778FbZ = (C32778FbZ) c0m4.get();
        FbUserSession fbUserSession = this.A01;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        boolean z = fbUserSessionImpl.A04;
        if (!z) {
            C5T5.A04(threadSummary, fbUserSessionImpl.A00);
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            if (c32778FbZ.A01 != C02P.A0Q || ((C18N.A1X(C273418w.A09(c32778FbZ.A04), 36312595573314905L) && !threadSummary.A2D) || threadSummary.A1B.size() <= 1 || (!threadKeyA0b.A1L() && !threadKeyA0b.A1P() && (!threadKeyA0b.A11() || !C18N.A1X(C273418w.A09(c32778FbZ.A05), 36314876201214891L))))) {
                if (((C34331dm) C273418w.A0D(c32778FbZ.A03)).A03(fbUserSession, 54) && (threadKey2 = threadSummary.A0i) != null && c32778FbZ.A01 == C02P.A0Q) {
                    if (threadSummary.A1B.size() > 1 && (threadKey2.A12() || AbstractC113405Tq.A00(threadSummary))) {
                        C273418w.A0G(c32778FbZ.A05);
                    } else if (user == null || user.A0D() || threadKey2.A1L() || threadKey2.A1P() || threadKey2.A1X() || (!C18N.A1X(C273418w.A09(c32778FbZ.A05), 36313372962659438L) && (((str = threadSummary.A1p) == null || AbstractC93724aA.A00(871).equals(str)) && user.A0C()))) {
                    }
                } else if (((C34331dm) C273418w.A0D(((C32778FbZ) c0m4.get()).A03)).A03(fbUserSession, 54) && user != null && user.A0D()) {
                    String str2 = fbUserSessionImpl.A00;
                    if (z || str2.equals(user.A17)) {
                    }
                } else {
                    C32778FbZ c32778FbZ2 = (C32778FbZ) c0m4.get();
                    if (!C18N.A1X(C273418w.A09(c32778FbZ2.A04), 36316628547284251L) || (threadKey = threadSummary.A0i) == null || c32778FbZ2.A01 != C02P.A0Q || !ThreadKey.A0q(threadKey) || !ECJ.A1P(c32778FbZ2.A02, 98344) || user == null || user.A0D()) {
                        return;
                    }
                }
            }
        }
        c34441dx.A00(17);
    }
}
