package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC140736iB {
    public static InterstitialTriggerContext A00;
    public static ThreadSummary A01;

    public static final InterstitialTriggerContext A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        A01 = threadSummary;
        InterstitialTriggerContext interstitialTriggerContextA00 = threadSummary != null ? ((C171527zV) AbstractC272018e.A05(68141)).A00(context, fbUserSession, null, threadSummary.A0i, threadSummary, AbstractC171537zW.A00(context, fbUserSession, threadSummary, null)) : null;
        A00 = interstitialTriggerContextA00;
        return interstitialTriggerContextA00;
    }

    public static final void A01(Context context, InterfaceC36287HMn interfaceC36287HMn, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadKey, 2);
        C5Rw.A01(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) AbstractC272018e.A07(context, 99300), threadKey, false, false).A03(interfaceC36287HMn);
    }
}
