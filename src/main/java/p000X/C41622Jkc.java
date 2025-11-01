package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Jkc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41622Jkc {
    public final C0M4 A03 = C271818c.A00(16676);
    public final C0M4 A02 = AbstractC36436HSr.A0X();
    public final C0M4 A04 = AbstractC36436HSr.A0d();
    public final C0M4 A05 = C271818c.A00(115162);
    public final C0M4 A01 = C271818c.A00(16702);
    public boolean A00 = false;

    public static void A00(FbUserSession fbUserSession, C41622Jkc c41622Jkc, String str, int i) {
        Activity activityA0C = AbstractC93754aD.A0C(c41622Jkc.A04);
        JX2 jx2 = (JX2) c41622Jkc.A05.get();
        if (C18N.A1X(C1CO.A08(), 2342153642001695770L)) {
            if (activityA0C == null) {
                C0M4 c0m4 = jx2.A03;
                AbstractC36440HSv.A12(c0m4, C18N.A0V(c0m4), "activity_is_null", i);
                return;
            }
            C39300Ile c39300IleA00 = C39300Ile.A00(activityA0C, C18N.A0Q(jx2.A01));
            C0M4 c0m42 = jx2.A03;
            C18N.A0V(c0m42).markerAnnotate(238954909, i, "optin_flow_type_before_fetch", c39300IleA00.A0C);
            boolean zA00 = jx2.A00(c39300IleA00);
            QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m42);
            if (zA00) {
                quickPerformanceLoggerA0V.markerPoint(238954909, i, "on_fetch_data");
                ((JXJ) jx2.A04.get()).A00(fbUserSession, new KIZ(fbUserSession, jx2, str, i), i);
                return;
            }
            quickPerformanceLoggerA0V.markerPoint(238954909, i, "on_not_fetch_data");
        }
        ((C41704Jm7) jx2.A00.get()).A01(fbUserSession, str, i);
    }
}
