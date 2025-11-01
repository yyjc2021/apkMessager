package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.F5k */
/* loaded from: classes7.dex */
public final class C32205F5k extends F6Z {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "muted_reactions_thread_summary");
        if (threadSummaryA0o != null) {
            FbUserSession fbUserSession = this.A00;
            F6Z.A0G(threadSummaryA0o, fbUserSession);
            C34589Gc0.A00(threadSummaryA0o.A0i, ECK.A0c(fbUserSession));
        }
    }
}
