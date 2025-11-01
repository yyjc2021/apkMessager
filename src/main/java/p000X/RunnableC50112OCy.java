package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;

/* renamed from: X.OCy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50112OCy implements Runnable {
    public static final String __redex_internal_original_name = "MSGRClickRetryQPLLogging$trackClickRetry$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C94134as A01;
    public final /* synthetic */ C46978MYy A02;

    @NeverInline
    public RunnableC50112OCy(FbUserSession fbUserSession, C94134as c94134as, C46978MYy c46978MYy) {
        this.A01 = c94134as;
        this.A00 = fbUserSession;
        this.A02 = c46978MYy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C94134as c94134as = this.A01;
        C46978MYy c46978MYy = this.A02;
        long jA0B = C18N.A0B(C1CO.A03(), 72622987827741922L);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (C46978MYy c46978MYy2 : c94134as.A00) {
            if (C24750yX.areEqual(c46978MYy2.A01, c46978MYy.A01) && C24750yX.areEqual(c46978MYy2.A04, c46978MYy.A04) && C24750yX.areEqual(c46978MYy2.A05, c46978MYy.A05) && C24750yX.areEqual(c46978MYy2.A03, c46978MYy.A03) && C24750yX.areEqual(c46978MYy2.A02, c46978MYy.A02) && c46978MYy2.A00 >= c46978MYy.A00 - jA0B) {
                hashSetA0x.add(c46978MYy2);
            }
        }
        c94134as.A00 = hashSetA0x;
        hashSetA0x.add(c46978MYy);
        if (c94134as.A00.size() >= 3) {
            C273418w.A0C(c94134as.A03).markEventBuilder(5510216, "retry_click").annotate("activity_handler_class", c46978MYy.A01).annotate("view_class", c46978MYy.A04).annotate("view_id", c46978MYy.A05).annotate("event_module", c46978MYy.A03).annotate("event_class", c46978MYy.A02).setLevel(3).report();
            c94134as.A00 = AnonymousClass001.A0x();
        }
    }
}
