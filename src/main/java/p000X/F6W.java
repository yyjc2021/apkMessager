package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class F6W extends F6Z {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public FTN A0A;

    public static User A00(ThreadSummary threadSummary, F6W f6w, C35858H4w c35858H4w, User user) {
        Long l;
        if (user == null) {
            return null;
        }
        boolean zA1Q = C18P.A1Q(98344);
        f6w.A03.get();
        boolean zA1O = AnonymousClass001.A1O(zA1Q ? 1 : 0);
        C1CP c1cpA0j = ECH.A0j(user);
        Boolean bool = c35858H4w.isMsgBlockedByViewer;
        if (bool != null && !zA1O) {
            c1cpA0j.A2A = bool.booleanValue();
        }
        Boolean bool2 = c35858H4w.isFBBlockedByViewer;
        if (bool2 != null && !zA1O) {
            boolean zBooleanValue = bool2.booleanValue();
            c1cpA0j.A1q = zBooleanValue;
            if (!zBooleanValue && (l = c35858H4w.isFBBlockedTimestamp) != null) {
                c1cpA0j.A0I = l.longValue();
            }
        }
        Boolean bool3 = c35858H4w.isBannedByPageViewer;
        if (bool3 != null) {
            c1cpA0j.A1p = bool3.booleanValue();
            if (threadSummary != null && C2P5.A0D(threadSummary)) {
                c1cpA0j.A2A = c35858H4w.isBannedByPageViewer.booleanValue();
            }
        }
        Boolean bool4 = c35858H4w.isPseudoBlockedByViewer;
        if (bool4 != null) {
            c1cpA0j.A2J = bool4.booleanValue();
        }
        return ECF.A11(c1cpA0j);
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "change_viewer_status_thread_summary");
        if (threadSummaryA0o != null) {
            ECK.A1T(this.A01, threadSummaryA0o);
            AbstractC35722Gzq.A0V(this.A06, threadSummaryA0o);
        }
        C2NI c2ni = (C2NI) AbstractC93744aC.A0b(67092);
        User user = (User) bundle.getParcelable("change_viewer_status_thread_user");
        if (user != null) {
            ((C48332Ba) this.A09.get()).A04(ECG.A15(user), true);
            c2ni.A00(user.A0n);
        }
    }
}
