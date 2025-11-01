package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.sync.analytics.FullRefreshReason;

/* renamed from: X.HAb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35981HAb implements Runnable {
    public static final String __redex_internal_original_name = "HMPSController$requestDeltaSnapshot$1";
    public final /* synthetic */ C58453TGs A00;

    public RunnableC35981HAb(C58453TGs c58453TGs) {
        this.A00 = c58453TGs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C58453TGs c58453TGs = this.A00;
        FbUserSession fbUserSession = c58453TGs.A01;
        C24750yX.A0G(fbUserSession, 1);
        C1EZ c1ezA09 = ECG.A09(C1EO.A00(((GCI) C272118f.A01(100564)).A00(fbUserSession, FullRefreshReason.A02), fbUserSession, CallerContext.A0B("HMPSController"), AbstractC22359AkK.A0J(), C18M.A00(188), 1250522494), true);
        C273418w.A0J(c58453TGs.A06, new EZ5(c58453TGs, 10), c1ezA09);
    }
}
