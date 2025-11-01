package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6dC */
/* loaded from: classes4.dex */
public final class C137956dC {
    public static boolean A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C1072752b c1072752b = (C1072752b) C1C7.A04(fbUserSession, 49244);
        if (((Boolean) AbstractC272018e.A05(98344)).booleanValue()) {
            return !(threadSummary == null || c1072752b.A02(threadSummary.A0i) == null) || C2TH.A04(threadSummary);
        }
        return false;
    }
}
