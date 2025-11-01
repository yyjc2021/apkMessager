package com.facebook.messaging.threadwarning.plugins.core.inboxlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.AbstractC31971Xk;
import p000X.C02M;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C35509GtY;
import p000X.C461721e;
import p000X.C5Vq;

/* loaded from: classes2.dex */
public final class ThreadWarningInboxLifecycleImplementation {
    public boolean A00;
    public final Context A01;
    public final C0X0 A02;
    public final FbUserSession A03;

    public ThreadWarningInboxLifecycleImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A01 = context;
        this.A02 = c0x0;
        this.A03 = fbUserSession;
    }

    public static final void A00(Context context, C0X0 c0x0, ThreadWarningInboxLifecycleImplementation threadWarningInboxLifecycleImplementation) {
        C02M.A05("ThreadWarningInboxLifecycleImplementation.maybeShowWarningDialog", -1309715152);
        try {
            C461721e c461721e = (C461721e) C272118f.A01(98532);
            ThreadSummary threadSummary = c461721e.A00;
            Integer num = c461721e.A01;
            if (threadSummary != null && num != null) {
                C35509GtY c35509GtY = (C35509GtY) AbstractC272018e.A05(98533);
                int iIntValue = num.intValue();
                FbUserSession fbUserSession = threadWarningInboxLifecycleImplementation.A03;
                c35509GtY.A01(context, c0x0, fbUserSession, threadSummary, iIntValue);
                if (iIntValue == 4 && AbstractC31971Xk.A00(context)) {
                    C5Vq c5Vq = (C5Vq) C272118f.A01(66042);
                    ThreadKey threadKey = threadSummary.A0i;
                    C24750yX.A0C(threadKey);
                    c5Vq.A04(fbUserSession, threadKey, "thread_warning");
                }
            }
            c461721e.A00 = null;
            c461721e.A01 = null;
            C02M.A00(-237799376);
        } catch (Throwable th) {
            C02M.A00(-1826451707);
            throw th;
        }
    }
}
